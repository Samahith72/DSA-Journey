import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);

        int[] result = new int[deck.length];
        Queue<Integer> queue = new LinkedList<>();

        for(int i=0;i < deck.length;i++){
            queue.offer(i);
        }

        for(int card: deck){
            int idx = queue.poll();
            result[idx] = card;

            if(!queue.isEmpty()){
                queue.offer(queue.poll());
            }
        }

        return result;
    }
}