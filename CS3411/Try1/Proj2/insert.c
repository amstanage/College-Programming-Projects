#include <stdio.h>
#include <stddef.h>
#include <string.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <unistd.h>
#include <stdio.h>

int insert(int fd, void *buf, size_t bytes, size_t offset){
char temp [256];

  //checking if open of file was successful, if not exit.
  if( fd == -1){
    printf("Attempt to open file failed.\n");
    return -1;
  }

  if( (int)offset < 0 ){
    printf("Offset must be positive. And less than file size.\n");
    return -1;
  }

  lseek(fd, offset, SEEK_SET);

int j = 0;
  while(read(fd, &temp[j], sizeof(char)) != 0) { j++; }

  // printf("%s\n", temp);

  lseek(fd, offset, SEEK_SET);

  for (int i = 0; i < bytes; i++){
    write(fd, &buf[i], sizeof(char));
  }

  for (int i = 0; i < strlen(temp); i++){
    write(fd, &temp[i], sizeof(char));
  }

  return (int)bytes;

}

int main(int argc, char** argv){
int fd;
char* buf[11];
size_t size = 10;
size_t offset = 3;

// printf("%d", size);

sprintf(buf, "1234567890");
fd = open("/Users/Alex/Google Drive File Stream/My Drive/School/CS3411/Proj2/test.txt", O_RDWR | O_CREAT);

insert(fd, buf, size, offset);
}
