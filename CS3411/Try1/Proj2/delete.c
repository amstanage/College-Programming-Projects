#include <stdio.h>
#include <stddef.h>
#include <string.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <unistd.h>
#include <stdio.h>

int delete(int fd, size_t bytes, size_t offset){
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

  lseek(fd, offset + bytes, SEEK_SET);

  int j = 0;
    while(read(fd, &temp[j], sizeof(char)) != 0) { j++; }

  lseek(fd, offset, SEEK_SET);

  for (int i = 0; i < strlen(temp); i++){
    write(fd, &temp[i], sizeof(char));
  }


ftruncate(fd, lseek(fd, -bytes, SEEK_END));
return bytes;
}

// int main(int argc, char** argv){
// int fd;
// size_t size = 10;
// size_t offset = 3;
//
// // printf("%d", size);
//
// fd = open("/Users/Alex/Google Drive File Stream/My Drive/School/CS3411/Proj2/test2.txt", O_RDWR | O_CREAT);
//
// delete(fd, size, offset);
// }
