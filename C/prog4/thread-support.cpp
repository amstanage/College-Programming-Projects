// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 03/31/2017
// PROGRAM ASSIGNMENT #4
// FILE NAME : thread-support.cpp
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------

#include <stdio.h>
#include <string.h>
#include <iostream>
#include "thread.h"
using namespace std;

void checkRoom(int n, int * count, int * vacate, int * leave, int i, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord);
void goToParty(int n, int * count, int * vacate, int * leave, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord );
void leaveParty(int n, int * count, int * vacate, int * leave, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord );

// -----------------------------------------------------------
// FUNCTION  xxyyzz : checkRoom
//     checking room for students
// PARAMETER USAGE :
//    a list of all parameters and their meaning
// FUNCTION CALLED :
//    a list of functions that are called by this one
// -----------------------------------------------------------
void checkRoom(int n, int * count, int * vacate, int * leave, int i, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord){
    enter->Lock();
    exit->Lock();
    
    print->Lock();
    cout << "The landlord checks the room for the " << i + 1 <<"th time." << endl;
    print ->Unlock();
    
    if(*count > n ){
        //Too many people in the room
        
        print->Lock();
        cout << "The landlord finds " << *count <<" students in the room and breaks up the party." << endl;
        print->Unlock();
        *leave = 1;
        
        exit->Unlock(); //allow students to exit
        
        print->Lock();
        cout << "The landlord finishes checking and forces everyone to leave" << endl;
        print -> Unlock();
        
        landlord->Lock();   //landlord waits until everyone is gone
        landlord->Unlock();
        *leave = 0;
        
        print->Lock();
        cout << "The landlord leaves the room and the room is empty" << endl;
        print->Unlock();
        
        enter->Unlock();
    }else if(*count == 0){
        print->Lock();
        cout << "The landlord finds the room has no students and leaves." << endl;
        print->Unlock();
    }else{
        if(*vacate == 1){
            exit->Unlock();
            
            print->Lock();
            cout << "The landlord is about to retire and forces everyone to leave." << endl;
            print->Unlock();
            
            landlord->Lock();
            landlord->Unlock();
            
            print->Lock();
            cout << "The landlord leaves the room and the room is empty" << endl;
            print->Unlock();
            
            enter->Unlock();
            return;
        }
        //there are less people in the room than the max limit allowed by the landlord
        print->Lock();
        cout << "The landlord finds there are " << *count << " students in the room (condition being good) and leaves." << endl;
        print->Unlock();
        
        exit->Unlock();
        enter->Unlock();
    }
    
    
}

// -----------------------------------------------------------
// FUNCTION  xxyyzz : goToParty
//     telling a student to go to the party
// PARAMETER USAGE :
//    a list of all parameters and their meaning
// FUNCTION CALLED :
//    a list of functions that are called by this one
// -----------------------------------------------------------

void goToParty(int n, int * count, int * vacate, int * leave, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord){
    print->Lock();
    cout << "	Student " << n << " waits to enter the room." << endl;
    print->Unlock();
    
    enter->Lock();
    exit->Lock();
    
    *count = *count + 1;
    
    if (*count == 1) {
        landlord->Lock();
    }
    
    print->Lock();
    cout << "	Student " << n << " enters the room. " << *count << " students in the room." << endl;
    print->Unlock();
    
    exit->Unlock();
    enter->Unlock();
}

// -----------------------------------------------------------
// FUNCTION  xxyyzz : (function name)
//     the purpose of this function
// PARAMETER USAGE :
//    a list of all parameters and their meaning
// FUNCTION CALLED :
//    a list of functions that are called by this one
// -----------------------------------------------------------
void leaveParty(int n, int * count, int * vacate, int * leave, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord){
    print->Lock();
    cout << "	Student " << n << " waits to leave the room." << endl;
    print->Unlock();
    
    enter->Lock();
    exit->Lock();
    
    *count = *count + 1;
    
    if (*count == 1) {
        landlord->Lock();
    }
    
    print->Lock();
    cout << "	Student " << n << " leaves the room. " << *count << " students in the room." << endl;
    print->Unlock();
    
    exit->Unlock();
    enter->Unlock();
}
