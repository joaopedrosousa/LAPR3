int main(void) {
          int buffer[5] = {39, 59, 79, 89, 99};
          int length = 5;
          int* head = &buffer[4];
          int* tail = &buffer[0];
          int value;
         for(int i=0;i<length;i++){
                 printf(" %d ",buffer[i]);
         }
         printf("\n");
         int result = dequeue_value(buffer, length, tail, head, &value);
         for(int i=0;i<length;i++){
                 printf(" %d ",buffer[i]);
         }
         printf("\n");
         printf("head: %d \n",head);
         printf("tail: %d \n",tail);

         if (result==1) {
                 printf("Dequeued value: %d\n", value);
         } else {
                 printf("Queue is empty.\n");
         }
         return 0;
}