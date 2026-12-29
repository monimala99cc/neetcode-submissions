class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int i=0;
        int j=0;
        int sum=0;
        int avg=0;
        int count=0;

        while(j-i+1<k){
            sum=sum+arr[j];
            j++;
        }

        while(j<arr.length){

            sum=sum+arr[j];
            avg=sum/k;

            if(avg>=threshold){
                count++;
            }

            sum=sum-arr[i];
            i++;
            j++;
        }
        return count;
    }
}