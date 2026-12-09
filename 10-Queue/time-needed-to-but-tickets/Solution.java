import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Integer> queue = new LinkedList<>();

        int time = 0;

        for(int i=0;i<tickets.length;i++){
            queue.offer(i);
        }


        while(tickets[k] > 0){
            int person = queue.poll();

            tickets[person] = tickets[person] -1;
            time++;

            if(tickets[person] > 0){
                queue.offer(person);
            }
        }

        return time;

    }
}