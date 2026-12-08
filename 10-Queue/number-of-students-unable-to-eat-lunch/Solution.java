import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        
        Queue<Integer> queue = new LinkedList<>();

        for(int student: students){
            queue.offer(student);
        }


        int index =0;
        int rotation=0;

        while(!queue.isEmpty()){
            if(queue.peek() == sandwiches[index]){
                queue.poll();
                index++;
                rotation=0;
            }else{
                queue.offer(queue.poll());
                rotation++;

                if(rotation == queue.size()){
                    break;
                }
            }
        }


        return queue.size();
    }
}