class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> result = new ArrayList<>();
        List<String> list = new ArrayList<>();
        Map<String, List<String>> map= new HashMap<>();
        int size= strs.length;
        
        for(String s: strs){

            char[] chr = s.toCharArray();
            Arrays.sort(chr);
            String key= String.valueOf(chr);
            if(map.containsKey(key)){
                list= map.get(key);
                list.add(s);
                map.put(key, list);
            }
            else{
                List<String> l= new ArrayList<>();
                l.add(s);
                map.put(key,l);
            }
        }
        for (Map.Entry<String, List<String>> e : map.entrySet()) {
            result.add(e.getValue());
        
        }
        return result;
    }
}
