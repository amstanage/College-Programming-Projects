// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 03/17/2017
// PROGRAM ASSIGNMENT #3
// FILE NAME : thread-main.cpp
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------

#include <iostream>
#include <math.h>
#include <iomanip>
#include "thread.h"
#include <stdio.h>
#include <string.h>
#include <unistd.h>

// -----------------------------------------------------------
// FUNCTION  main : (function name)
//     creating threads and printing output and reading a file
// PARAMETER USAGE :
//    a list of all parameters and their meaning
// FUNCTION CALLED :
//    a list of functions that are called by this one
// -----------------------------------------------------------


int main(int argc, char** argv){

    char buf[1024];
    //local array
    int *array;
    //array size and for loop variables
    int size, k, i, j;

    //read in size of the array
    cin >> size;

    evenOddThread * even[size];
    evenOddThread * odd[size];

    k = (size/2) + 1;


    //set array to given size
    array = new int [ size ];

    //fill array with file values
    for(i = 0; i < size; i++)
        cin >> array[i];

    //output needed by instructions through stdout
    sprintf(buf, "Concurrent Even-Odd Sort\n\n");
    write(1, buf, strlen(buf));

    sprintf(buf,"Number of input data = %d\n", size);
    write(1, buf, strlen(buf));

    //printing input array
    sprintf(buf, "Input array:\n");
    write(1, buf, strlen(buf));
    usleep(10);
    for( i = 0; i < size; i++ )
        cout << setw(4) << array[i];
    cout << endl << endl << endl;


    int temp = 0;

    for ( temp = 1; temp < k + 1; temp++){
      sprintf(buf,"Iteration %d\n", temp);
      write(1, buf, strlen(buf));
      usleep(1000);
      cout << "        Odd Pass:" << endl;
      for(i = 0; i < size; i+=2){
        even[i] = new evenOddThread(i, array, true);
        even[i]->Begin();
      }

      for(i = 0; i < size; i+=2){
        even[i]->Join();
      }
      cout << "        Even Pass:" << endl;
        for(j = 1; j < size; j+=2){
          odd[j] = new evenOddThread(j, array, true);
          odd[j]->Begin();
        }

        for(j = 1; j < size; j+=2){
          odd[j]->Join();
        }

      sprintf(buf, "Result after iteration %d:\n", temp);
      write(1, buf, strlen(buf));
      usleep(10);
      for(i = 0; i < size; i++){
        if(i % 20 == 0 && i != 0){
          cout << endl;
        }
        cout << setw(4) << array[i];
      }
      cout << endl;
    }

    //Final print, exit and return

    cout << endl << "Final result after iteration " << k << ": " << endl;
    usleep(10);
    for(int i = 0; i < size; i++){
      if(i % 20 == 0 && i != 0){
        cout << endl;
      }
      cout << setw(4) << array[i];
    }
    cout << endl;

    Exit();
    return 0;

}
