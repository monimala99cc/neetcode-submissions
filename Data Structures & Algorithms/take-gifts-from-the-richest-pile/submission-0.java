class Solution {
    public long pickGifts(int[] gifts, int k) {

        Queue<Integer> max_heap = new PriorityQueue<>(Comparator.reverseOrder());
        long sum =0;

        for(int i = 0;i<gifts.length;i++){

            max_heap.offer(gifts[i]);
        }

        for(int i =0;i<k;i++){

            int sq=(int) Math.sqrt(max_heap.poll());
            max_heap.offer(sq);
        }
        System.out.println(max_heap);
        System.out.println(max_heap.size()) ;
       while (!max_heap.isEmpty()) {
         sum += max_heap.poll();
        }
        return sum;
    }
}