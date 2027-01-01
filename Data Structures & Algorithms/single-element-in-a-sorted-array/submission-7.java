class Solution {
    public int singleNonDuplicate(int[] nums) {
        int start= 0;
         int end= nums.length-1;

         int s_arr1=0;
         int s_arr2=0;

         while(start<=end){
            if(nums.length==1){
                return nums[start];
            }

            if(nums[start]!= nums[start+1]){
                return nums[start];
            }

            if(nums[end] != nums[end-1]){
                //System.out.println("end: "+end);
                return nums[end];
            }

            int mid= start +((end-start)/2);
             //System.out.println("mid: "+mid);
            if(nums[mid]!=nums[mid+1] && nums[mid]!= nums[mid-1]){
                return nums[mid];
            }

            if(nums[mid]==nums[mid+1]){
                s_arr1=(mid-1)-start+1;
                s_arr2=end-(mid+2)+1;

                if(s_arr1%2!=0){
                end=mid-1;
            }
            else if(s_arr2!=0){
                start=mid+2;
            }

            }

            else {
                s_arr1=(mid-2)-start+1;
                s_arr2=end-(mid+1)+1;

                if(s_arr1%2!=0){
                end=mid-2;
            }
            else if(s_arr2!=0){
                start=mid+1;
            }
            }

         }

         return 0;
    }
}