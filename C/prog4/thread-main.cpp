// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 03/31/2017
// PROGRAM ASSIGNMENT #4
// FILE NAME : thread-main.cpp
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------

#include <stdio.h>
#include <string.h>
#include "thread.h"
#include <iostream>
using namespace std;

//main-------------------------------------------------------------------------

// -----------------------------------------------------------
// FUNCTION  xxyyzz : (function name)
//     the purpose of this function
// PARAMETER USAGE :
//    a list of all parameters and their meaning
// FUNCTION CALLED :
//    a list of functions that are called by this one
// -----------------------------------------------------------
int main( int argc, char** argv){
    //prog vars and loop iterator
    int m; //number of times he checks
    int n; //max number of students without break up
    int k; //total num of students in apartment
    int i; //iterator for loops
    Mutex * print = new Mutex ("Print Lock");
    Mutex * enter = new Mutex ("Enter Lock");
    Mutex * exitMute = new Mutex ("Exit Lock");
    Mutex * landlord = new Mutex("Landlord Lock");
    
    char buf[1024];
    
    if(argc == 4){
        m = atoi(argv[1]);
        n = atoi(argv[2]);
        k = atoi(argv[3]);
        
        //landlord checks m times.
        if(m == 0){
            m = 5;
        }
        //max allowed students in the room
        if(n == 0){
            n = 5;
        }
        //total number of student in apt
        if(k == 0){
            k = 10;
        }
        
    }else{
        print->Lock();
        cout << "Please enter 4 arguments in the form prog4 m n k. Exiting Now!" << endl;
        print->Unlock();
        exit(0);
    }
    
    int * count = new int;
    count = 0;
    int * vacate = new int;
    vacate = 0;
    int * leave = new int;
    leave = 0;
    
    StudentThread *stuThread[k];
    for(i = 0; i < k; i++){
        stuThread[i] = new StudentThread(i, count, vacate, leave, print, enter, exitMute, landlord);
        stuThread[i] -> Begin();
    }
    
    LandlordThread *lordThread;
    lordThread = new LandlordThread(m,n,count, vacate, leave, print, enter, exitMute, landlord);
    lordThread -> Begin();
    
    for(i = 0; i < k; i++){
        stuThread[i] -> Join();
    }
    lordThread -> Join();
    Exit();
    return 69;
    
}
