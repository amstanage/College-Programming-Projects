#include <sys/types.h>
#include <math.h>
#include <stdio.h>
#include <sys/time.h>
#include <limits.h>
#include <string.h>
#include <stdlib.h>
#include <unistd.h>
/*
Useage: ./beetle  N nBeetles outputInterval -sim -print

Compilation: gcc -std=c99 -o beetle beetle.c -lm
*/
unsigned int simulate = 0;  /* User wants real-time simulation */
unsigned int print = 0;     /* User wants ASCII depiction of beetle lifetime */

int main(int argc, char *argv[]){

  unsigned int dim;           /* N */
  unsigned int beetles;       /* Number of beetles */
  int outputInterval;         /* Moves between output */
  int outputCtr;              /* Moves since last output */
  int i;                      /* Loop counter */
  float direction;            /* Direction */
  float x;                    /* Beetle location horizontal */
  float y;                    /* Beetle location vertical */
  unsigned int ttd;           /* Seconds to death of a beetle */
  unsigned int min_time;      /* Minimum time some beetle lived */
  unsigned int max_time;      /* Maximum time some beetle lived */
  unsigned int total;         /* Total lifetime of all beetles */
  char **beetleLives;         /* Pointer to array of strings. Each
  string depicts one beetle life */

  dim = atoi(argv[1]);
  beetles = atoi(argv[2]);
  outputInterval = atoi(argv[3]);

  /*Testing different input values
  printf("dim is: %d\nbeetles is: %d\ninterval is: %d\n" ,dim,beetles,outputInterval);
  return 0;*/

  if ((argc>4) && (strcmp("-sim",argv[4])==0)) simulate=1;
  if ((argc>5) && (strcmp("-print",argv[5])==0)) print=1;
  if (print) beetleLives=malloc(beetles*sizeof(char *));

  /*if value of square negative print error and exit run*/
  if((int)dim < 0 || dim > INT_MAX ){
    printf("Size of square must be an integer greater than 0\n");
    return 0;
  }

  /*if number of beetles negative print error and exit run*/
  if((int)beetles <= 0 || beetles > UINT_MAX ){
    printf("Number of beetles must be an integer greater than 0\n");
    return 0;
  }

  /*if ouputInterval is less than 0 or larger than ulong_max exit run*/
  if(outputInterval < 0 || outputInterval > ULONG_MAX ){
    printf("Output Interval must be positive and less than ULONG_MAX.\n");
    return 0;
}

if(argc > 6){
  printf("Too many arguments\n");
}

  min_time=LONG_MAX;
  max_time=0;
  total=0;

  for (i=0;i<beetles;i++){
    if (print) beetleLives[i]=malloc(10);
    x=0;y=0;ttd=0;outputCtr=0;
    while ( (x>=-(float)dim) && (x<(float)dim)&&
    (y>=-(float)dim) && (y<(float)dim)   ){
      direction=2.0*M_PI*(float)random()/RAND_MAX;
      y+=sin(direction);
      x+=cos(direction);
      ttd+=1;
      outputCtr++;
      if (outputCtr==outputInterval){
        printf("Beetle %d at coordinates (%f,%f).\n",i,x,y);
        outputCtr=0;
      }
      if (simulate) sleep(1);
      if (print) strcat(beetleLives[i],"*");
    }
    printf("Beetle %d sadly is dead in %u seconds. Tried to reach coordinates (%f,%f).\n",i,ttd,x,y);
    total+=ttd; /* Out of while => beetle is dead */
    if (ttd<min_time) min_time=ttd;
    if (ttd>max_time) max_time=ttd;
  }
  printf("mean life = %f\nmax life = %ld\nmin life = %ld\n",
  total/(double)beetles, max_time, min_time);
  if (print){
    for (i=0;i<beetles;i++)printf("%s\n",beetleLives[i]);
  }
}
