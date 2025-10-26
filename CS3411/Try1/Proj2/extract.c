#include <stdio.h>
#include <stddef.h>
#include <string.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <unistd.h>
#include <stdio.h>

int extract(int fd, void *buf, size_t bytes, size_t offset){

  char temp [256];

  //attempt to open file and get descriptor, if failed error.--------------------
  if( fd == -1 ){
    printf("Attempt to open file failed.\n");
    return -1;
  }

  //if trying to delete bytes not in the file or greater than the file, error-----
    if( (int)offset < 0 ){
      printf("Offset must be positive and less than the file size.\n");
      return -1;
    }

    lseek(fd, offset, SEEK_SET);

int i = 0;
    for(i =0 ; i < (int)bytes; i++){
     read(fd, &buf[i], sizeof(char) != 0);
   }

    int j = 0;
      while(read(fd, &temp[j], sizeof(char)) != 0) { j++; }

    lseek(fd, offset, SEEK_SET);

    for (i = 0; i < strlen(temp); i++){
      write(fd, &temp[i], sizeof(char));
    }


  ftruncate(fd, lseek(fd, -bytes, SEEK_END));

printf("%s\n", buf);

  return bytes;

}
// 
// int main(int argc, char** argv){
// int fd;
// char* buf[100];
// size_t size = 10;
// size_t offset = 3;
//
// // printf("%d", size);
//
// fd = open("/Users/Alex/Google Drive File Stream/My Drive/School/CS3411/Proj2/test3.txt", O_RDWR | O_CREAT);
//
// extract(fd, buf, size, offset);
// }
