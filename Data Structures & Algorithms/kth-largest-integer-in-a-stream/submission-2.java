class KthLargest {

    int k=0;
    int [] nums= {};
    Queue<Integer> min_heap = new PriorityQueue<>();

    public KthLargest(int k, int[] nums) {

        this.k=k;
        this.nums=nums;
        for(int i=0;i<nums.length;i++){

            min_heap.offer(nums[i]);

            if(min_heap.size()>k){
                min_heap.poll();
            }
        }

        
    }
    
    public int add(int val) {

        min_heap.offer(val);

        if(min_heap.size()>k){
            min_heap.poll();
        }
        
        int result=min_heap.peek();
        return result;
    }
}
