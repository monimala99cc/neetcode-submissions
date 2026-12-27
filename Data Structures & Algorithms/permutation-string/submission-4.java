class Solution {
    public boolean checkInclusion(String s1, String s2) {

        char[] s1_array= s1.toCharArray();
        char[] s2_array= s2.toCharArray();

        if(s1_array.length> s2_array.length) return false;

        int i=0;
        int j=0;
        int k= s1_array.length;


        Map<Character, Integer> freq= new HashMap<>();

        

        for(Character c: s1_array){

            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        int count =freq.size();
        while(j-i+1<k){

            if(freq.containsKey(s2_array[j])){
                int update= freq.get(s2_array[j]);
                update--;
                freq.put(s2_array[j], update);
                if(update==0) count --;
                 else if(update==-1) count++;
            }

            j++;
        }

        while(j<s2_array.length){

            char in =  s2_array[j];
            if(freq.containsKey(in)){
                int update= freq.get(in);
                update--;
                freq.put(in, update);
            if(update==0) count --;
            else if(update==-1) count++;
            }

            if(count ==0) return true;

            char out = s2_array[i];
            if(freq.containsKey(out)){
                int update= freq.get(out);
                update++;
                freq.put(out, update);
            if(update==0) count --;
            else if(update==1) count++;
            }

            i++;
            j++;

        }
        return false;
    }
}
