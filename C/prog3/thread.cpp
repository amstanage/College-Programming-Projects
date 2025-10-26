// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 03/17/2017
// PROGRAM ASSIGNMENT #3
// FILE NAME : thread.cpp
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------


#include <iostream>
#include "thread.h"
#include <stdio.h>
#include <string.h>

evenOddThread::evenOddThread(int Index, int Array[],bool Pass):index(Index),array(Array),pass(Pass)
{
}

//---------------------------------------------------------------//
//  Merge Thread Class body:
//     each merging thread determines the position of a given
//        element in the merged array
//---------------------------------------------------------------//

void evenOddThread::ThreadFunc()
{
     Thread::ThreadFunc();
     char buf[1024];
     if(index % 2 == 0){
       sprintf(buf, "        Thread %d Created\n        Thread %d compares x[%d] and x[%d]\n\n",index,index,index - 1,index);
       write(1,buf,strlen(buf));
       if(array[index - 1] > array[index]){
         sprintf(buf, "        Thread %d swaps x[%d] and x[%d]\n",index, index - 1,index);
         write(1,buf,strlen(buf));
         int temp = array[index - 1];
         array[index - 1] = array[index];
         array[index] = temp;
       }

       //thread is done comparing and swapping
       sprintf(buf, "        Thread %d exits\n\n", index);
       write(1,buf,strlen(buf));
       pass = false;

     }else{
       sprintf(buf, "        Thread %d Created\n        Thread %d compares x[%d] and x[%d]\n\n",index,index,index - 1,index);
       usleep(10);
       write(1,buf,strlen(buf));
       if(array[index - 1] > array[index]){
         sprintf(buf, "        Thread %d swaps x[%d] and x[%d]\n",index, index - 1,index);
         usleep(10);
         write(1,buf,strlen(buf));
         int temp = array[index - 1];
         array[index - 1] = array[index];
         array[index] = temp;
       }

       //thread is done computing and swapping
       sprintf(buf, "        Thread %d exits\n\n", index);
       usleep(10);
       write(1,buf,strlen(buf));
       pass = true;
     }
      // thread exit
     Exit();
   }

// end of merge.cpp
