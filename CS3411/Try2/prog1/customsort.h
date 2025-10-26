#include <unistd.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <string.h>
#include <stdio.h>
#include <stdlib.h>


/*
* Alex Stanage CS3411 Sum 2018
* customsort prog1
* Instructor: Gorkem Asilioglu
*
*/

void term(char* file){
  //variables and  buffers for strings
  int fd, num, i, lineCount;
  char c;
  char message[256];
  char** file_lines;

  lineCount=0;

  fd = open(file, O_RDONLY);

  //error message if open fails
  if (fd == -1){
    sprintf(message, "The file you are trying to open can't be opened\n");
    write(1, message, strlen(message));
  }

  num = read(fd, &c, 1);
  i = 0;

  //counting number of lines in file
  while(num > 0){
    if(c == '\n'){
      lineCount++;
    }
    num=read(fd,&c,1);
  }

  //allocating space for lines
  file_lines = malloc(sizeof(char *) * lineCount);

  // printf("%d\n",lineCount);

  //returning to beginning of file
  lseek(fd, 0, SEEK_SET);

  //loop to store lines in file_lines
  for(int j = 0; j < lineCount; j++){

    //variable to count each character
    i=0;

    //count characters in each line
    do{
      i++;
      num = read(fd,&c,1);
    }
    while(num > 0 && c != '\n');

    //go back to beginning of line and save it into file_lines[j]
    lseek(fd, -i, SEEK_CUR);
    file_lines[j] = malloc(sizeof(char) * i+1);
    num = read(fd, file_lines[j], i);

    // printf("%s", file_lines[j]);
  }


  for(int j = 0; j < lineCount; j++){
    sprintf(message, "%s", file_lines[j]);
    write(1, message, strlen(message));
  }


  //close file descriptor
  close(fd);
  free(file_lines);
  for(int j = 0; j < lineCount; j++){
    free(file_lines[j]);
  }
}

//-----------------------------------------------------------------------------
/*
*Section used for outputting to a file rather than stdout
*takes 2 files as args, first is input file, second is output file*
*/
void out(char* file, char* output){
  int in;
  in = open(file, O_RDONLY);

  int out;
  out = open(output, O_CREAT | O_RDWR, 0644);

  //variables and  buffers for strings
  int num, i, lineCount;
  char c;
  char message[256];
  char** file_lines;

  lineCount=0;

  //error message if open fails
  if (in == -1){
    sprintf(message, "The file you are trying to open can't be opened\n");
    write(1, message, strlen(message));
  }

  num = read(in, &c, 1);
  i = 0;

  //counting number of lines in file
  while(num > 0){
    if(c == '\n'){
      lineCount++;
    }
    num=read(in,&c,1);
  }

  //allocating space for lines
  file_lines = malloc(sizeof(char *) * lineCount);

  // printf("%d\n",lineCount);

  //returning to beginning of file
  lseek(in, 0, SEEK_SET);

  //loop to store lines in file_lines
  for(int j = 0; j < lineCount; j++){

    //variable to count each character
    i=0;

    //count characters in each line
    do{
      i++;
      num = read(in,&c,1);
    }
    while(num > 0 && c != '\n');

    //go back to beginning of line and save it into file_lines[j]
    lseek(in, -i, SEEK_CUR);
    file_lines[j] = malloc(sizeof(char) * i+1);
    num = read(in, file_lines[j], i);

    // printf("%s", file_lines[j]);
  }

  for(int j = 0; j < lineCount; j++){
    sprintf(message, "%s", file_lines[j]);
    write(out, message, strlen(message));
  }


  //close file descriptor
  close(in);
  free(file_lines);
  for(int j = 0; j < lineCount; j++){
    free(file_lines[j]);
  }
  close(out);
}
