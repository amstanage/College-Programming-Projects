// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 4/21/2017
// PROGRAM ASSIGNMENT #4
// FILE NAME : thread-main.cpp
// PROGRAM PURPOSE :
//    handling the thread creation and joining
// -----------------------------------------------------------

#include <iostream>
#include "thread.h"

// -----------------------------------------------------------
// FUNCTION  main : (function name)
//     starting master thread and having it wait
// PARAMETER USAGE :
//    argc, argv
// FUNCTION CALLED :
//    Begin(), Join(), atoi()
// -----------------------------------------------------------
int main(int argc, const char * argv[]) {
    int i = 0;
    
    if (argc == 1){
        i = 30;
    } else {
        i = atoi(argv[1]);
    }
    
    //making, starting, and waiting for threads
    
    MasterThread *master;
    master = new MasterThread( 1 , i);
    master->Begin();
    master->Join();
    
    Exit();
    return 69;
    
}
