// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 03/31/2017
// PROGRAM ASSIGNMENT #4
// FILE NAME : thread.cpp
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------
#include "thread.h"
#include <stdio.h>
#include <string.h>
#include <iostream>

void checkRoom(int n, int * count, int * vacate, int * leave, int i, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord);
void goToParty(int n, int * count, int * vacate, int * leave, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord );
void leaveParty(int n, int * count, int * vacate, int * leave, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord );

LandlordThread::LandlordThread(int m, int n, int * count, int * vacate, int * leave, Mutex * print, Mutex * enter, Mutex * exit, Mutex * landlord):m(m), n(n), count(count), vacate(vacate), leave(leave), print(print), enter(enter), exit(exit), landlord(landlord)
{}

void LandlordThread::ThreadFunc(){
    int i,j;
    for(i = 0; i <= n; i++){
        Delay();
        if(i == n){
            *vacate = 1;
        }
        
        checkRoom(m, count, vacate, leave, i, print, enter, exit, landlord);
        
        if(i == n){
            continue;
        }
        for(int i = 0; i < 10000; i++){
        Delay();
        }
    }
    
    print->Lock();
    cout << "After checking the room " << n << " times, the landlord retires and is on vacation!" << endl;
    print ->Unlock();
    
}

StudentThread::StudentThread(int num, int * count, int * vacate, int * leave, Mutex * print, Mutex * enter, Mutex * exit,Mutex * landlord)
:num(num), count(count), vacate(vacate), leave(leave), print(print), enter(enter), exit(exit),landlord(landlord)
{}

void StudentThread::ThreadFunc(){
    print->Lock();
    cout << "Student " << num << " starts." << endl;
    print->Unlock();
    
    while(1){
        for(int i = 0; i < 10000; i++){
        Delay();
        }
        
        if(*vacate == 1){
            print->Lock();
            cout << "Student " << num << " terminates." << endl;
            print->Unlock();
            
            Exit();
        }
        goToParty(num, count, vacate, leave, print, enter, exit, landlord);
        
        for(int i = 0; i < 10000; i++){
        Delay();
        }
        if(*vacate == 1 || *leave==1){
            break;
        }
    }
    
    leaveParty(num, count, vacate, leave, print, enter, exit, landlord);
    
    if(*vacate == 1){
        print->Lock();
        cout << "Student " << num << " terminates." << endl;
        print->Unlock();
        Exit();
    }
    for(int i = 0; i < 10000; i++){
    Delay();
    }
    if(*vacate == 1){
        print->Lock();
        cout << "Student " << num << " terminates." << endl;
        print->Unlock();
        Exit();
    }
    
}
