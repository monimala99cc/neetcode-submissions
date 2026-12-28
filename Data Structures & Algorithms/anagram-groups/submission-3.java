class Solution {
    public List<List<String>> groupAnagrams(String[] s) {
        Map<String,List<String>> map = new HashMap<>();
        List<List<String>> result= new ArrayList<>();

        for(int i=0;i<s.length;i++){
            char[] c = s[i].toCharArray();
            
            Arrays.sort(c);
            String sorted = new String(c);

            if(map.containsKey(sorted)){
                List<String> list=map.get(sorted);
                list.add(s[i]);
                map.put(sorted,list);
            }
            else{
                List<String> sublist= new ArrayList<>();
                sublist.add(s[i]);
                map.put(sorted,sublist);
            }
        }
        for (List<String>  value : map.values()) {
            result.add(value);
        }
        return result;
    }
}
