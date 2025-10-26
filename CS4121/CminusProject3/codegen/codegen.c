#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <util/string_utils.h>
#include <util/symtab.h>
#include <util/dlink.h>
#include "reg.h"
#include "codegen.h"
#include "symfields.h"
#include "types.h"

extern int globalOffset;

static void printDataDeclaration(DNode decl) {
	printf("%s\n",(char*)dlinkNodeAtom(decl));
}

//print out prologue for assembly
void emitProcedurePrologue(DList instList,SymTable symtab, int index) {

	char *name = (char*)SymGetFieldByIndex(symtab,index,SYM_NAME_FIELD);

	char* inst = nssave(2,"\t.globl ",name);
	dlinkAppend(instList,dlinkNodeAlloc(inst));
	inst = nssave(3,"\t.type ",name,",@function");
	dlinkAppend(instList,dlinkNodeAlloc(inst));
	inst = nssave(2,name,":\tnop");
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	inst = ssave("\tpushq %rbp");
	dlinkAppend(instList,dlinkNodeAlloc(inst));
	inst = ssave("\tmovq %rsp, %rbp");
	dlinkAppend(instList,dlinkNodeAlloc(inst));
}

//print out the data section of assembly
void emitDataPrologue(DList dataList) {

	printf("\t.section\t.rodata\n");
	printf("\t.int_wformat: .string \"%%d\\n\"\n");
	printf("\t.str_wformat: .string \"%%s\\n\"\n");
	printf("\t.int_rformat: .string \"%%d\"\n");
	if (globalOffset != 0)
		printf("\t.comm _gp, %d, 4\n",globalOffset);

	dlinkApply(dataList,(DLinkApplyFunc)printDataDeclaration);
	printf("\t.text\n");
}

static void printInstruction(DNode inst) {
	printf("%s\n",(char*)dlinkNodeAtom(inst));
}

void emitInstructions(DList instList) {

	dlinkApply(instList,(DLinkApplyFunc)printInstruction);
}


void emitExit(DList instList) {

  char *inst = ssave("\tleave");
  dlinkAppend(instList,dlinkNodeAlloc(inst));
  inst = ssave("\tret");
  dlinkAppend(instList,dlinkNodeAlloc(inst));
}

void emitAssignment(DList instList,SymTable symtab,int lhsRegIndex, int rhsRegIndex) {
	char *inst;

	 inst = nssave(5,  "\tmovl ", (char*)SymGetFieldByIndex(symtab,rhsRegIndex,SYM_NAME_FIELD),
			", (", get64bitIntegerRegisterName(symtab, lhsRegIndex), ")");
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	freeIntegerRegister((int)SymGetFieldByIndex(symtab,rhsRegIndex,SYMTAB_REGISTER_INDEX_FIELD));
	freeIntegerRegister((int)SymGetFieldByIndex(symtab,lhsRegIndex,SYMTAB_REGISTER_INDEX_FIELD));
}

void emitReadVariable(DList instList, SymTable symtab, int addrIndex) {
        char *inst;

	inst = nssave(3,"\tmovl $", READ_INTEGER_FMT, ", %edi");
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	// inst = nssave(3,"\tmovl ", (char*)SymGetFieldByIndex(symtab,addrIndex,SYM_NAME_FIELD), ", %esi");
	inst = nssave(3,"\tmovq ", get64bitIntegerRegisterName(symtab, addrIndex), ", %rsi");
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	inst = ssave("\tmovl $0, %eax");
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	inst = ssave("\tcall scanf");
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	freeIntegerRegister((int)SymGetFieldByIndex(symtab,addrIndex,SYMTAB_REGISTER_INDEX_FIELD));
}

static void makeLabel(char label[20]) {
	static int labelCount = 0;

	snprintf(label,19,".L%d",labelCount++);
}

int emitIfTest(DList instList, SymTable symtab, int regIndex) {
	char label[20];
	makeLabel(label);

	int treg = allocateIntegerRegister();
	char *symReg = getIntegerRegisterName(treg);
	int tregIndex = SymIndex(symtab,symReg);
	SymPutFieldByIndex(symtab,tregIndex,SYMTAB_REGISTER_INDEX_FIELD,(Generic)treg);

	char* inst = nssave(2,"\tmovl $-1, ", symReg);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	inst = nssave(4,"\ttestl ",(char*)SymGetFieldByIndex(symtab,regIndex,SYM_NAME_FIELD), ", ",symReg);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	freeIntegerRegister((int)SymGetFieldByIndex(symtab,regIndex,SYMTAB_REGISTER_INDEX_FIELD));
	freeIntegerRegister(treg);

	inst = nssave(2,"\tje ",label); /* jump to false*/
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	return SymIndex(symtab,label);
}

void emitEndBranchTarget(DList instList, SymTable symtab, int endLabelIndex) {
	char* inst = nssave(2,SymGetFieldByIndex(symtab,endLabelIndex,SYM_NAME_FIELD),":\t nop");

	dlinkAppend(instList, dlinkNodeAlloc(inst));
}

int emitThenBranch(DList instList, SymTable symtab, int elseLabelIndex) {
	char label[20];
	makeLabel(label);

	char* inst = nssave(2,"\tjmp ",label);

	dlinkAppend(instList, dlinkNodeAlloc(inst));

	emitEndBranchTarget(instList,symtab,elseLabelIndex);

	return SymIndex(symtab,label);
}

int emitWhileJumpPoint(DList instList,SymTable symtab) {
	char label[20];
	makeLabel(label);

	char *inst = nssave(2,label,":\tnop");

	dlinkAppend(instList,dlinkNodeAlloc(inst));

	return SymIndex(symtab,label);
}

int emitWhileLoopTest(DList instList, SymTable symtab, int regIndex) {
	char label[20];
	makeLabel(label);

	int treg = allocateIntegerRegister();
	char *symReg = getIntegerRegisterName(treg);
	int tregIndex = SymIndex(symtab,symReg);
	SymPutFieldByIndex(symtab,tregIndex,SYMTAB_REGISTER_INDEX_FIELD,(Generic)treg);

	char* inst = nssave(2,"\tmovl $-1, ", symReg);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	inst = nssave(4,"\ttestl ",(char*)SymGetFieldByIndex(symtab,regIndex,SYM_NAME_FIELD), ", ",symReg);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	freeIntegerRegister((int)SymGetFieldByIndex(symtab,regIndex,SYMTAB_REGISTER_INDEX_FIELD));
	freeIntegerRegister(treg);

	inst = nssave(2,"\tje ",label);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	return SymIndex(symtab,label);
}

void emitWhileReverse(DList instList, SymTable symtab, int beginLabelIndex, int endLabelIndex) {
	char *inst = nssave(2,"\tjmp ",(char*)SymGetFieldByIndex(symtab,beginLabelIndex,SYM_NAME_FIELD));

	dlinkAppend(instList,dlinkNodeAlloc(inst));

	inst = nssave(2,(char*)SymGetFieldByIndex(symtab,endLabelIndex,SYM_NAME_FIELD),":\t nop");

	dlinkAppend(instList,dlinkNodeAlloc(inst));
}

void emitWriteExpression(DList instList,SymTable symtab, int regIndex, char *syscallService) {
	char *inst;

        inst = nssave(3,"\tmovl ", (char*)SymGetFieldByIndex(symtab,regIndex,SYM_NAME_FIELD), ", %esi");
	dlinkAppend(instList,dlinkNodeAlloc(inst));
	inst = ssave("\tmovl $0, %eax");
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	freeIntegerRegister((int)SymGetFieldByIndex(symtab,regIndex,SYMTAB_REGISTER_INDEX_FIELD));

	inst = nssave(3, "\tmovl $",syscallService, ", %edi");
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	inst = ssave("\tcall printf");
	dlinkAppend(instList,dlinkNodeAlloc(inst));
}

static int emitBinaryExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand, char* opcode) {
	char* leftName = (char*)SymGetFieldByIndex(symtab,leftOperand,SYM_NAME_FIELD);
	char* rightName = (char*)SymGetFieldByIndex(symtab,rightOperand,SYM_NAME_FIELD);

	char* inst = nssave(6,"\t",opcode," ", rightName,", ",leftName);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	freeIntegerRegister((int)SymGetFieldByIndex(symtab,rightOperand,SYMTAB_REGISTER_INDEX_FIELD));
	return leftOperand;
}

int emitOrExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
	return emitBinaryExpression(instList,symtab,leftOperand,rightOperand,"orl");
}

int emitAndExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
	return emitBinaryExpression(instList,symtab,leftOperand,rightOperand,"andl");
}

int emitNotExpression(DList instList, SymTable symtab, int operand) {
	char* opName = (char*)SymGetFieldByIndex(symtab,operand,SYM_NAME_FIELD);

	char* inst = nssave(2, "\txorl $1, ", opName);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	return operand;
}

static int emitBinaryCompareExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand,
				       char *opcode) {

	leftOperand = emitBinaryExpression(instList,symtab,leftOperand,rightOperand,"cmpl");
	freeIntegerRegister((int)SymGetFieldByIndex(symtab,rightOperand,SYMTAB_REGISTER_INDEX_FIELD));

	char *inst = nssave(2,"\tmovl $0, ", (char*)SymGetFieldByIndex(symtab,leftOperand,SYM_NAME_FIELD));
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	int tregIndex = getFreeIntegerRegisterIndex(symtab);

	inst = nssave(2,"\tmovl $1, ",(char*)SymGetFieldByIndex(symtab,tregIndex,SYM_NAME_FIELD));
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	return emitBinaryExpression(instList,symtab,leftOperand,tregIndex,opcode);
}

int emitEqualExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
    return emitBinaryCompareExpression(instList,symtab,leftOperand,rightOperand,"cmove");
}

int emitNotEqualExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
  return emitBinaryCompareExpression(instList,symtab,leftOperand,rightOperand,"cmovne");
}

int emitLessEqualExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
  return emitBinaryCompareExpression(instList,symtab,leftOperand,rightOperand,"cmovle");
}

int emitLessThanExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
  return emitBinaryCompareExpression(instList,symtab,leftOperand,rightOperand,"cmovl");
}

int emitGreaterEqualExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
  return emitBinaryCompareExpression(instList,symtab,leftOperand,rightOperand,"cmovge");
}

int emitGreaterThanExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
  return emitBinaryCompareExpression(instList,symtab,leftOperand,rightOperand,"cmovg");
}

int emitAddExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
	return emitBinaryExpression(instList,symtab,leftOperand,rightOperand,"addl");
}

int emitSubtractExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
	return emitBinaryExpression(instList,symtab,leftOperand,rightOperand,"subl");
}

int emitMultiplyExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
	return emitBinaryExpression(instList,symtab,leftOperand,rightOperand,"imull");
}

int emitDivideExpression(DList instList, SymTable symtab, int leftOperand, int rightOperand) {
		int leftReg = (int)SymGetFieldByIndex(symtab,leftOperand,SYMTAB_REGISTER_INDEX_FIELD);
		int rightReg = (int)SymGetFieldByIndex(symtab,rightOperand,SYMTAB_REGISTER_INDEX_FIELD);
		char *inst;

	        inst = nssave(3,"\tmovl ",(char*)SymGetFieldByIndex(symtab,leftOperand,SYM_NAME_FIELD), ", %eax");
	        dlinkAppend(instList,dlinkNodeAlloc(inst));


		inst = ssave("\tcdq");
		dlinkAppend(instList,dlinkNodeAlloc(inst));

		inst = nssave(2,"\tidivl ",(char*)SymGetFieldByIndex(symtab,rightOperand,SYM_NAME_FIELD));
		dlinkAppend(instList,dlinkNodeAlloc(inst));

	        inst = nssave(2,"\tmovl %eax, ", (char *)SymGetFieldByIndex(symtab, leftOperand, SYM_NAME_FIELD));
		dlinkAppend(instList,dlinkNodeAlloc(inst));


	        freeIntegerRegister(rightReg);

		return leftOperand;
}

int emitVarAddress(DList instList, SymTable symtab, int varIndex) {


	int regIndex = getFreeIntegerRegisterIndex(symtab);

	char* regName = (char*)get64bitIntegerRegisterName(symtab, regIndex);

	int offset = (int)SymGetFieldByIndex(symtab,varIndex,SYMTAB_OFFSET_FIELD);
	char offsetStr[10];
	char *inst;

	snprintf(offsetStr,9,"%d",offset);

        inst = nssave(2,"\tmovq $_gp,", regName);

	dlinkAppend(instList,dlinkNodeAlloc(inst));
	inst = nssave(4,"\taddq $", offsetStr, ", ", regName);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	return regIndex;

}

int emitArrAddress(DList instList, SymTable varSymtab, int varIndex, SymTable regSymtab, int subIndex) {
	int regIndex = getFreeIntegerRegisterIndex(regSymtab);
	int varTypeIndex = (int)SymGetFieldByIndex(varSymtab,varIndex,SYMTAB_TYPE_INDEX_FIELD);

	if (isArrayType(regSymtab,varTypeIndex)) {
		char* regName = get64bitIntegerRegisterName(regSymtab, regIndex);
		int offset = (int)SymGetFieldByIndex(varSymtab,varIndex,SYMTAB_OFFSET_FIELD);
		char offsetStr[10];

		snprintf(offsetStr,9,"%d",offset);

		char *inst;
		if (offset < 0)
			inst = nssave(2,"\tmovq %rbp, ",regName);
		else
		 	inst = nssave(2,"\tmovq $_gp, ", regName);

		dlinkAppend(instList,dlinkNodeAlloc(inst));
		inst = nssave(4,"\taddq $", offsetStr, ", ", regName);
		dlinkAppend(instList,dlinkNodeAlloc(inst));

	        char* subReg32Name = (char*)SymGetFieldByIndex(regSymtab,subIndex,SYM_NAME_FIELD);
		char* subRegName = get64bitIntegerRegisterName(regSymtab, subIndex);

		inst = nssave(4,"\tmovslq ", subReg32Name, ", ", subRegName);
		dlinkAppend(instList,dlinkNodeAlloc(inst));

		inst = nssave(2,"\timulq $4, ", subRegName);
		dlinkAppend(instList,dlinkNodeAlloc(inst));

		/* compute element address */
		inst = nssave(4,"\taddq ", subRegName, ", ", regName);
		dlinkAppend(instList,dlinkNodeAlloc(inst));
	}
	else {
		char msg[80];

		snprintf(msg,80,"Scalar variable %s used as an array",
				(char*)SymGetFieldByIndex(varSymtab,varIndex,SYM_NAME_FIELD));
		Cminus_error(msg);
	}

	freeIntegerRegister((int)SymGetFieldByIndex(regSymtab,subIndex,SYMTAB_REGISTER_INDEX_FIELD));

	return regIndex;

}

int emitLoadVar(DList instList, SymTable symtab, int regIndex) {

	int newRegIndex = getFreeIntegerRegisterIndex(symtab);

	char* newRegName = (char*)SymGetFieldByIndex(symtab,newRegIndex,SYM_NAME_FIELD);

	char* regName = (char*) get64bitIntegerRegisterName(symtab, regIndex);

	char *inst;

	inst = nssave(4,"\tmovl (",regName,"), ", newRegName);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	freeIntegerRegister((int)SymGetFieldByIndex(symtab,regIndex,SYMTAB_REGISTER_INDEX_FIELD));

	return newRegIndex;

}

int emitLoadIntConst(DList instList, SymTable symtab, int intIndex) {
	int regIndex = getFreeIntegerRegisterIndex(symtab);
	char* regName = (char*)SymGetFieldByIndex(symtab,regIndex,SYM_NAME_FIELD);

	char *intName = SymGetFieldByIndex(symtab,intIndex,SYM_NAME_FIELD);

	char *inst = nssave(4,"\tmovl $", intName, ", ", regName);

	dlinkAppend(instList,dlinkNodeAlloc(inst));

	return regIndex;

}

static char* makeDataDeclaration(DList dataList, SymTable symtab, int stringIndex) {
	static int stringNum = 0;
	char* string = (char*)SymGetFieldByIndex(symtab,stringIndex,SYM_NAME_FIELD);
	char* strLabel = (char*)malloc(sizeof(char)*15);

	snprintf(strLabel,15,".string_const%d",stringNum++);

	char* strChars = substr(string,1,strlen(string)-2); /**< the string constant w/o quotes */
	char* decl = nssave(4,strLabel,": .string \"",strChars,"\"");
	dlinkAppend(dataList,dlinkNodeAlloc(decl));

	free(strChars);

	return strLabel;
}

int emitLoadStringConstantAddress(DList instList, DList dataList, SymTable symtab, int stringIndex) {
	char *strLabel = makeDataDeclaration(dataList,symtab,stringIndex);

	int regIndex = getFreeIntegerRegisterIndex(symtab);
	char* regName = (char*)SymGetFieldByIndex(symtab,regIndex,SYM_NAME_FIELD);

	char* inst = nssave(4,"\tmovl $", strLabel, ", ", regName);
	dlinkAppend(instList,dlinkNodeAlloc(inst));

	free(strLabel);

	return regIndex;
}

void addIdToSymtab(DNode node, AddIdStructPtr data) {

	int symIndex = (int)dlinkNodeAtom(node);
	int typeIndex = (int)SymGetFieldByIndex(data->symtab,symIndex,SYMTAB_TYPE_INDEX_FIELD);

	if (typeIndex == -1) {
		SymPutFieldByIndex(data->symtab,symIndex,SYMTAB_TYPE_INDEX_FIELD,(Generic)data->typeIndex);
		typeIndex = data->typeIndex;
	}

        int size = (int)SymGetFieldByIndex(data->symtab,typeIndex,SYMTAB_SIZE_FIELD);

        SymPutFieldByIndex(data->symtab,symIndex,SYMTAB_OFFSET_FIELD,(Generic)(data->offset));
        data->offset += size;
}

bool isArrayType(SymTable symtab, int typeIndex) {
    char *typeString = SymGetFieldByIndex(symtab,typeIndex,SYM_NAME_FIELD);

    return (bool)(strchr(typeString,'[') != NULL);
}
