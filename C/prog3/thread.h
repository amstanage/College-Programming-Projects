// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 03/17/2017
// PROGRAM ASSIGNMENT #3
// FILE NAME : thread-main.cpp
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------

// Header files
#include "ThreadClass.h"

class evenOddThread : public Thread
{
     public:
          // constructor
          evenOddThread(int Index, int Array[],bool Pass);

     private:
          void ThreadFunc();       // thread body
          int index;
          int *array;
          bool pass; //even = true odd = false
};
