class Solution {
    public List<Integer> findAnagrams(String s, String p) {

       
        char[] str= s.toCharArray();
        char[]  ptr= p.toCharArray();

       
        Map<Character,Integer> ptr_Map= new HashMap<>();

        List<Integer> result=new ArrayList<>();
    

        int i=0;
        int j=0;
        int k=ptr.length;

        if(ptr.length >str.length){
                return result;
                }
        
        for (char c : p.toCharArray()) {
        ptr_Map.put(c, ptr_Map.getOrDefault(c, 0) + 1);
        }

        int count = ptr_Map.size();

        while(j-i+1<k){

            if (ptr_Map.containsKey(str[j])) {
            ptr_Map.put(str[j], ptr_Map.get(str[j]) - 1);   
            if(ptr_Map.get(str[j])==0){
                count--;
            }
            }
            j++;
        }

        while(j<str.length){
         
        char in= str[j];

        if (ptr_Map.containsKey(in)) {
            ptr_Map.put(in, ptr_Map.get(in) - 1); 
            if(ptr_Map.get(str[j])==0){
                count--;
            }

            } 

           if(count==0){
                result.add(i);
            }
            char out= str[i];
            if (ptr_Map.containsKey(out)) {
        ptr_Map.put(str[i], ptr_Map.getOrDefault(str[i], 0) + 1); 
        if(ptr_Map.get(out)==1){
                count++;
            }      
        }
        i++;
        j++;
        }

    return result;

    }
}
