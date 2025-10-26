// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 03/31/2017
// PROGRAM ASSIGNMENT #4
// FILE NAME : thread.h
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------

#ifndef _THREAD_H
#define _THREAD_H

#include "ThreadClass.h"

//-----------------------------------------------------------------------------

//tennant thread class with constructor
class StudentThread : public Thread {
    //constructor for the StudentThread
public:
    StudentThread(int num, int * count, int * vacate, int * leave, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord);
    
    void ThreadFunc();
    int num;
    int *count, *vacate, *leave;
    Mutex * print, *enter, *exit,*landlord;
};

class LandlordThread : public Thread {
    
    //constructor
public:
    LandlordThread(int m, int n, int * count, int * vacate,int * leave, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord  );
    
    void ThreadFunc();
    int m,n;
    int *vacate,*count,*leave;
    Mutex *print,*enter,*exit,*landlord;
    
    
    
};
#endif
