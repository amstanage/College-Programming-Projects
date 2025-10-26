int dosum(int array[], int arraysize) {
    int sum;
    sum = 0;

    /*
     * ADD CODE HERE
     */

     for (int i = 0; i < arraysize ; i++ ){
       sum += array[i];
     }

    return sum;
}

int domax(int array[], int arraysize) {
    int max;
    max = 0;

    /*
     * ADD CODE HERE
     */

     for(int i = 0; i < arraysize; i++ ){
       if(max < array[i]){
         max = array[i];
       }
     }


    return max;
}
