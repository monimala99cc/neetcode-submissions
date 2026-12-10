class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length()!=t.length()){
            return false;
        }

        char[] character1=s.toCharArray();
        char [] character2=t.toCharArray();

        Map<Character,Integer> map1= new HashMap<>();
        Map<Character,Integer> map2= new HashMap<>();

        for(int c=0;c<character1.length;c++ ){
            if(map1.containsKey(character1[c])){
                    int k = map1.get(character1[c]);
                    k++;
                    map1.put(character1[c],k);
                }
            else{
               map1.put(character1[c], 1);

            }
            }


        for(int c=0;c<character2.length;c++ ){
            if(map2.containsKey(character2[c])){
                    int k = map2.get(character2[c]);
                    k++;
                    map2.put(character2[c],k);
                }
            else{
                map2.put(character2[c], 1);

            }
            }
                
        if(map1.equals(map2)){
            return true;
        }

        return false;

    }

}