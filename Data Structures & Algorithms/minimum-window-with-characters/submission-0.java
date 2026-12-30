class Solution {
    public String minWindow(String s, String t) {
        
        if(t.length()>s.length()){
            return "";
        }

        char[] s_char= s.toCharArray();
        char[] t_char= t.toCharArray();
        String result="";
        int i=0;
        int j=0;
        
        Map<Character, Integer> map= new HashMap<>();

        for(int l=0;l<t_char.length;l++){
            map.put(t_char[l],map.getOrDefault(t_char[l],0)+1);
        }

        int count = map.size();
        int best=s.length() + 1; 

        while(j<s_char.length){

            if(map.containsKey(s_char[j])){
                int f= map.get(s_char[j]);
                f--;
                if(f>0){
                    map.put(s_char[j],f);
                }
                else if(f==0){
                    count--;
                    map.put(s_char[j],f);
                }
                else{
                    map.put(s_char[j],f);
                }
            }

            while(count ==0){
                
                if(map.containsKey(s_char[i])){
                int f= map.get(s_char[i]);
                f++;
                if(f>0){
                    count++;
                    map.put(s_char[i],f);
                }
                else{
                    map.put(s_char[i],f);
                }
               
            }
            if (j - i + 1 < best) {
                best = j - i + 1;
                result = s.substring(i, j + 1);
            }
            i++;

            }
             j++;

        }

        return result; // but need to return string in th final code
    }
}
