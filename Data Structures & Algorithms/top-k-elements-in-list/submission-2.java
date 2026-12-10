class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        int size= nums.length;
        List<Integer> list = new ArrayList<>();


        Map <Integer, Integer> map= new HashMap<>();

        for(int i =0;i<nums.length;i++){

            if(map.containsKey(nums[i])){

                int j =map.get(nums[i]);
                j++;
                map.put(nums[i],j);
            }
            else{
                map.put(nums[i],1);
            }
        }

        PriorityQueue<int[]> min_heap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            min_heap.offer(new int[]{entry.getKey(), entry.getValue()});
            if (min_heap.size() > k) {
                min_heap.poll();
            }
        }
        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = min_heap.poll()[0];
        }
            return result;

}
}

