// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 4/21/2017
// PROGRAM ASSIGNMENT #6
// FILE NAME : thread.cpp
// PROGRAM PURPOSE :
//    handling what the threads do
// -----------------------------------------------------------

#include <stdio.h>
#include "thread.h"
#include <string.h>

static int Primes [100];

//Master constructor

MasterThread::MasterThread(int ThreadID, int n){
    char buf[1024];

    UserDefinedThreadID = ThreadID;
    num = n;

    sprintf(buf, "Master starts\n");
    write(1, buf, strlen(buf));
}

void MasterThread::ThreadFunc(){
    Thread::ThreadFunc();
    int i, line = 0;
    char buf[1024];

    for(i = 0; i < 100; i++) {
      Primes[i] = 0;
    }

    P2 = new PrimeThread(2,1,0);
    P2->Begin();

    //between 2 and n to P2
    for(i = 3; i <= num; i++){
        sprintf(buf, "Master sends %d to P2\n", i);
        write(1, buf, strlen(buf));

        P2->Channel->Send( &i, sizeof(int) );
    }

    i = -1;
    sprintf(buf, "Master sends END\n");
    write(1, buf, strlen(buf));
    P2->Channel->Send( &i, sizeof(int) );

    //wait for threads to print
    P2->Join();

    //print between 1 and n

    sprintf(buf,"Master prints the complete result set:\n");
    for(i = 0;i < num;i++){
        if(line > 17){
            sprintf(buf + strlen(buf), "\n");
            line = 0;
        }
        if(Primes[i] != 0){
            sprintf( buf + strlen( buf ), "%4d", Primes[i] );
            line+=1;
        }
    }

    sprintf( buf + strlen( buf ), "\n" );
    write( 1, buf, strlen( buf ) );

    sprintf( buf, "Master Terminates\n" );
    write( 1, buf, strlen( buf ) );
    Exit();
  }

    //Master Thread has ended------------------------------------

    //Beginning of prime class and constructor-------------------


    PrimeThread::PrimeThread(int threadID, int prev, int count){
        char buf[1024];
        int i;
        ThreadID = threadID;
        next = NULL;
        prevThread = prev;
        Count = count;
        UserDefinedThreadID = threadID;


        Primes[count] = threadID;

        sprintf(buf,"%d: Channel%d-%d", threadID, prev, threadID );
        Channel = new SynOneToOneChannel(buf, prev, threadID);

        sprintf(buf, " ");
        for(i=0; i < count;i++){
            sprintf(buf+strlen(buf)," ");
        }
        sprintf(buf + strlen(buf),  "P%d starts and memorizes %d\n", threadID, threadID );
        write(1, buf, strlen(buf));
    }

    void PrimeThread::ThreadFunc(){
        Thread::ThreadFunc();
        int newNum, i;
        char buf[1024];

        while(1){
            Channel->Receive(&newNum, sizeof(int));
            if(newNum == -1) {
                break;
            }

            sprintf(buf, " ");
            for(i = 0; i < Count; i++){
                sprintf(buf + strlen(buf), " ");
            }
            sprintf(buf + strlen(buf), "P%d receives P%d\n", ThreadID,newNum);
            write(1,buf,strlen(buf));

            if((newNum % ThreadID) != 0){

                if(next == NULL){
                    sprintf(buf, " ");
                    for(i = 0; i < Count; i++){
                        sprintf(buf + strlen(buf), " ");
                    }
                    sprintf( buf+strlen(buf),"P%d creates P%d\n", ThreadID, newNum );
                    write( 1, buf, strlen(buf));

                next = new PrimeThread(newNum, ThreadID, Count + 1);
                next->Begin();

            }else{
                sprintf(buf, " ");
                for(i = 0; i < Count; i++){
                    sprintf(buf + strlen(buf), " ");
                }
                sprintf(buf+strlen(buf),"P%d sends %d to P%d\n", ThreadID, newNum,Primes[Count + 1]);
                write(1,buf,strlen(buf));

                next->Channel->Send(&newNum,sizeof(int));
              }

        }else{
          sprintf(buf," ");
          for(i=0; i < Count; i++){
            sprintf(buf + strlen(buf), " ");
          }
          sprintf(buf + strlen(buf), "P%d ignores %d\n",ThreadID, newNum);
          write(1,buf,strlen(buf));
        }
    }

    sprintf(buf, " ");
    for(i = 0; i < Count; i++){
      sprintf(buf + strlen(buf), " ");
    }
    sprintf(buf+strlen(buf), "P%d receives END\n", ThreadID);
    write(1,buf,strlen(buf));

    if(next != NULL){
      next->Channel->Send(&newNum,sizeof(int));
      next->Join();
    }
    Exit();
    }
