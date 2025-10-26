#include <unistd.h>
#include "customsort.h"
#include <string.h>
#include <stdio.h>

int main ( int argc, char** argv){
  char buf[50];

//checking num of cmd line args
  if (argc == 2){
    term(argv[1]);
  }else if(argc == 3){
    out(argv[1],argv[2]);
  }else{
    sprintf(buf, "Incorrect number of arguments\n");
    write(1, buf, strlen(buf));
  }
  return 0;
}
