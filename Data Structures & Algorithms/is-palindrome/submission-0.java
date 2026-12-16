class Solution {
    public boolean isPalindrome(String s) {

                char[] chr= s.toCharArray();
        for(int i=0;i<chr.length;i++){

            chr[i]= Character.toLowerCase(chr[i]);
        }
        System.out.println(chr);
        int l =chr.length;
        int j=l-1;
        int i=0;
        while(i<j){
            
            System.out.println("J:"+chr[j]);

            if(!Character.isLetterOrDigit(chr[i])|| Character.isWhitespace(chr[i])){
                i++;
                continue;
            }
            if(!Character.isLetterOrDigit(chr[j])|| Character.isWhitespace(chr[j])){
                j--;
                continue;
            }
            if(chr[i]!=(chr[j])){
                System.out.println("STRING: "+j);
                return false;
            }
            i++;
            j--;
            System.out.println("END STRING J: "+j);
            System.out.println("END STRING I: "+i);
        }
        return true;
        
    }
}
