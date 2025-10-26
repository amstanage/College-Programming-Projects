// -----------------------------------------------------------
// NAME : Alex Stanage                         User ID: amstanag
// DUE DATE : 04/14/2017
// PROGRAM ASSIGNMENT #5
// FILE NAME : README
// PROGRAM PURPOSE :
//    Create multiple threads to sort an array through stdin
// -----------------------------------------------------------

#include "ThreadClass.h"

class ElfThread : public Thread {
public:
  ElfThread(char *n, int i);
private:
  void ThreadFunc();
  char *name;
  int i;
}

class ReindeerThread : public Thread {
public:
  ReindeerThread(char *n, int i, int r);
private:
  void ThreadFunc();
char *name;
int i, r;

}

class SantaThread : public Thread {
public:
  SantanThread(char *n, int max, int r):
private:
  void ThreadFunc();
char *name;
int delivery, max, r;

}
