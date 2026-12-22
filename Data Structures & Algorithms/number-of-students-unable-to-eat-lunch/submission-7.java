class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> seen = new LinkedList<>();
         
         int counter = 0;
        for(int i = 0; i < students.length; i++){
        seen.offer(students[i]);
        }
        for(int j = 0; j < sandwiches.length; j++){
        while(seen.peek() != sandwiches[j] && counter != seen.size()){
         int save = seen.poll();
         seen.offer(save);
         counter++;
         
        }
       if(counter == seen.size()){
         return seen.size();
       }
       seen.poll();
        counter = 0;
        }
        

        return seen.size();

    }
}






//students = [1,1,0,0], sandwiches = [0,1,0,1]
// = [1,0,0,1],  sandwiches = [0,1,0,1]
//sandwiches = [0,0,1,1] , sandwiches = [0,1,0,1]
// [0,1,1], sandwiches = [1,0,1]
//[1,1,0], sandwiches = [0,1]
//[1,0], sandwiches = [0,1]
//[0,1], sandwiches = [0,1]
//[1], sandwhichsandwiches = [1]