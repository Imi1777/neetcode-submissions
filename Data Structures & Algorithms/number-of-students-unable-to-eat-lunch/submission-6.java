class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
       Queue<Integer> studentQueue = new LinkedList<>();
        int tracks = 0;
        for(int i = 0; i < students.length; i++){
          studentQueue.offer(students[i]);
        }
        int j = 0;
            while(j < sandwiches.length && !studentQueue.isEmpty() && tracks < studentQueue.size()){
              if(studentQueue.peek() == sandwiches[j]){
                int numStudent = studentQueue.poll();
                j++;
                tracks = 0;
              } else {
                int removeStudent = studentQueue.poll();
                studentQueue.offer(removeStudent);
                tracks++;
              }
        }
        return studentQueue.size();
    }
}


//sandwiches shape: 0 - circular, 1 - sandwiches,
//students are in queue[0,1,0,0,0,1,1]
//sandwhich are placed in stack
//sandwiches same "length" as the studnets
//student at the front == sandwhich take it and leave
//student != sandwhich, put the studnet at the end of queue
//keep going untill no students wants the top sandwich(while loop)
//return the number of studnts not able to eat


//what we need:
//a for loop
//while loop
//true and false staments
//return statment
//stack methoods