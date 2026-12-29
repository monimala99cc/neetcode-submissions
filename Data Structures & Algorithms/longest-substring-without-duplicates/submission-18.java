class Solution {
    public int lengthOfLongestSubstring(String s) {

        char[] c=s.toCharArray();
         System.out.println(c.length);
        if(c.length==1){
            return 1;
        }
        int max=0;
        int i=0;
        int j=0;
        Set<Character> set= new HashSet<>();
        while(j<c.length-1){
            while(j<=c.length-1 && !set.contains(c[j])){
                //System.out.println("j"+j);
               set.add(c[j]);
               //System.out.println(set);
               j++;
            }
           // System.out.println(set);
            max=Math.max(max,set.size());
            set.remove(c[i]);
            i++;
            //System.out.println("i:"+i);
            
            //System.out.println("max:"+max);

        }
        return max;
    }
}
