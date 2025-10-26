// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 04/14/2017
// PROGRAM ASSIGNMENT #5
// FILE NAME : thread.cpp
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------

#include "thread.h"
#include "ThreadClass.h"
#include "iostream"
Mutex * print = new Mutex ("Print Lock");

ElfThread::ElfThread(char *n, int i) : i(i), name(n){};

void ElfThread::ThreadFunc(){
  print.Lock();
  cout << "         Elf " << i << " starts." << endl;
  print.Unlock();
  while(1){
    Elf->wait();
    Thread::Delay();
    AskQuestion(i);
    Thread::Delay();
  }
};

ReindeerThread::ReindeerThread(char *n, int i, int r) : name(n), i(i), r(r){}

void ReindeerThread::ThreadFunc(){
print.Lock();
cout << "    Reindeer " << i << " starts." << endl;
print.Unlock();
while(1){
  deer->wait();
  Thread::Delay();
  ReindeerBack(i,r);
  WaitOthers();
  WaitSleigh();
  FlyOff();
  Thread::Delay();
}
}

void AskQuestion(int i){
 print.Lock();
 cout << "         Elf " << i << " has a question." << endl;
 print.Unlock();
}

void ReindeerBack(int i, int r){

}

void WaitOthers(){

}

void WaitSleigh(){

}

void FlyOff(){

}

void Sleep(){

}
