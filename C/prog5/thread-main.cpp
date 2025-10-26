// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 04/14/2017
// PROGRAM ASSIGNMENT #5
// FILE NAME : thread-main.cpp
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------

#include "thread.h"
#include "ThreadClass.h"
#include <iostream>
#include <stdlib.h>

Mutex * print = new Mutex("Print Lock");

// -----------------------------------------------------------
// FUNCTION  xxyyzz : main
//     Starting threads and running main program
// PARAMETER USAGE :
//    argc, argv
// FUNCTION CALLED :
//    a list of functions that are called by this one
// -----------------------------------------------------------
int main(int argc, char** argv){
    if(argc != 4){
      print.Lock();
      cout << "Not enough arguments, use format prog5 e r t" << endl;
      print.Unlock();
      exit(1);
    }

    int e, r, t;

    e = atoi(argv[1]);
    r = atoi(argv[2]);
    t = atoi(argv[3]);

    if(e == 0) e = 7;
    if(r == 0) r = 9;
    if(t == 0) t = 5;

    int i;

    ReindeerThread *deer[r];
    for(i = 0; i < r; i++ ) { deer[i] = new ReindeerThread("Reindeer",i,r);}

    ElfThread *elf[e];
    for(i = 0; i < e; i++){ elf[i] = new ElfThread("Elf", i); }

    SantaThread *santa = new SantaThread("Santa", t, r);

    for(i=0;i<r;i++){ deer[i]->Begin();}
    for(i=0;i<e;i++){ elf[i]->Begin();}
    santa->Begin();
    santa->Join();

    exit(0);
    return 84;

}
