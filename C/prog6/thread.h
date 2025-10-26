// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 4/21/2017
// PROGRAM ASSIGNMENT #6
// FILE NAME : thread.h
// PROGRAM PURPOSE :
//    thread mechanism
// -----------------------------------------------------------

#ifndef thread_h
#define thread_h

#include "ThreadClass.h"


//beginning of header file

class PrimeThread : public Thread {
public:
    PrimeThread( int threadID, int prev, int count);
    SynOneToOneChannel *Channel;
private:
    void ThreadFunc();
    int ThreadID, prevThread, Count;
    PrimeThread *next;

};

class MasterThread : public Thread {
public:
    MasterThread( int ThreadID, int n);
private:
    void ThreadFunc();
    int num;
    PrimeThread *P2;

};


#endif /* thread_h */
