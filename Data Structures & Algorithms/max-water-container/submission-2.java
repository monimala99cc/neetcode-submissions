class Solution {
    public int maxArea(int[] heights) {
        
        int len=heights.length;
        int l= len-1;
        int r=0;
        int width, height=0;
        int area=0;
        int amount =0;
        
        while(r<l){
            width = l-r;
            height= Math.min(heights[r], heights[l]);
            area= width*height;
            if (area>amount) amount = area;
            if(heights[r]<heights[l]) r++;
            else if(heights[r]>heights[l]) {
                l--;
            }
            else if(heights[r]==heights[l]) {
               r++;
               l--;
            }
            
  
        }
         return amount;
       }

       
}
