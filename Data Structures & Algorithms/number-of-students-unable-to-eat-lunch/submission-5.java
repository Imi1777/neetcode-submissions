class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> queue = new LinkedList<>();
        int failedAttempt = 0;
        int j = 0;
         for(int i = 0; i < students.length; i++){
            queue.offer(students[i]);
         }
        
        while(!queue.isEmpty() && failedAttempt < queue.size()){
            if(queue.peek() == sandwiches[j]){
              int remove = queue.poll();
              j++;
               failedAttempt = 0;
            } else {
                int currentstudent = queue.poll();
                queue.offer(currentstudent);
                failedAttempt++;
            }

        }
        return queue.size();

    }
}

//[1,1,0,0], sandwiches = [0,1,0,1]
//[1,0,0,1].   [0,1,0,1]
//[0,0,1,1] [0,1,0,1] = 1
//[0,1,1] [1,0,1]
//[1,1,0], [1,0,1] = 2
//[1,0], [0,1]
//[0,1], [0,1]
//[1], [1]
//[]

//enqueue - .offer(), dequeue - poll
//EX:students = [1,1,1,0,0,1], sandwiches = [1,0,0,0,1,1]
//[1,1,1,0,0,1] , [0,0,0,1,1]
//[1,1,0,0,1,1], [0,0,0,1,1]
//[1,0,0,1,1,1], [0,0,0,1,1]
//[0,0,1,1,1,1], [0,0,0,1,1]
//[0,1,1,1,1], [0,0,1,1]
//[1,1,1,1], [0,1,1]

//There are circular(0) and square(1) sandwiches
//all student stand on queue
//student perfer circular(0) and square(1) sandwiches
//same size with students and sandwiches
//sandwiches are placed in a stack. 
//if sandwich is on top the student take it and leaves the queue(dequeue)
//sandwich not on top, student leaves it and goes to the end of queue's end(enqueue)