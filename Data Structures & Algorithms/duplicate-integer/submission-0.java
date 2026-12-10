class Solution {

    public int counter(int[] array,int target){

        int count=0;
        for(int i=0; i< array.length;i++){
            
            if((array[i])==(target)){
                count++;
            }
        }
        return count;
    }
    public boolean hasDuplicate(int[] nums) {

        for (int i=0;i<nums.length;i++){
            int counter = counter(nums, nums[i]);
            if(counter>1){
                return true;
            }
        }
        return false;
        
    }
}