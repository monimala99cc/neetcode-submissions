class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int[] result = new int[2];
        int l = numbers.length;
        int i=0;
        int j=l-1;
        while(i<j){
            if(numbers[i]+numbers[j]>target){
                j--;
            }
            else if(numbers[i]+numbers[j]<target) {
                i++;
            }      
            
            else if(numbers[i]+numbers[j]==target){
            result[0]=1+i;
            result[1]=1+j;
            break;
        }
        }
        return result;
        
    }
}
