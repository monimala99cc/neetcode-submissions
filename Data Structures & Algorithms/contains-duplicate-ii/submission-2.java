class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int i=0;
        int j= 0;
        Set <Integer> set= new HashSet<>();

        while(j-i+1<=k){
        if(set.contains(nums[j])){
                    return true;
                }
            else{
                    set.add(nums[j]);
                    j++;
                }

        }
        while(j<nums.length){
         
                if(set.contains(nums[j])){
                    return true;
                }
                else{

                    set.add(nums[j]);
                   
                }
                set.remove(nums[i]);

                j++;
                i++;
            }
        return false;

        }
    }
