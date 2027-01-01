class Solution {
    public int findMin(int[] nums) {

        int start=0;
        int end= nums.length-1;
        int mid=0;
        int n=nums.length;

        while(start<=end){

             if(nums[start]< nums[end]){
            return nums[start];
        }

            mid= start + ((end-start)/2);

            int prev_index= (mid - 1 +n ) %n;
            int next_index = (mid +1)% n;

            if (nums[mid] <= nums[prev_index] && nums[mid]<=  nums[next_index]){
                return nums[mid];
            }

            else if(nums[start]<= nums[mid]){
                start=mid+1;
            }
            else if(nums[mid]<=nums[mid]){
                end = mid-1;
            }
            System.out.println("mid "+nums[mid]);

        }    
         return 0;
    }
}
