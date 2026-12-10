class Solution {

    public  int lastStoneWeight(int[] stones) {
        
        int[] result = new int[1];
        PriorityQueue<Integer> min_heap = new PriorityQueue<>((a,b)-> Integer.compare(b,a));

        //create the initial min heap


        for(int i =0 ; i <stones.length;i++){
            min_heap.offer(stones[i]);
        
        }

        while(min_heap.size()>1){
            
            int y= min_heap.poll();
            int x= min_heap.poll();

            System.out.println("X: "+x);
            System.out.println("Y: "+y);


        if(x<y){
            y=y-x;
            min_heap.offer(y);
            System.out.println("X-Y: "+y);
            System.out.println("new min heap"+min_heap);
        }
        System.out.println("min heap"+min_heap);

    }
    if (min_heap.size()==1) {

        return min_heap.peek();
     
        
    }

        return 0;
        
    }


}
