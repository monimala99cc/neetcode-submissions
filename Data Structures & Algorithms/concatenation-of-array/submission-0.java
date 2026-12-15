class Solution {
    public int[] getConcatenation(int[] nums) {

        List<Integer> list= new ArrayList<>();
        
        for(Integer i: nums){
            list.add(i);
        }
        list.addAll(list);
        int[] result= new int[list.size()];
        for(int i=0;i<list.size();i++){
            result[i] =list.get(i);
        }
        return result;

    }
}