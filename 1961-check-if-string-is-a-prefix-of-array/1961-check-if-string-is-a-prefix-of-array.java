class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        boolean ans;
        String str = "";

        for(int i = 0; i<words.length; i++){
            if(!s.contains(words[i])){
                return false;
            }
            else{
                str += words[i];

                if(str.equals(s)){
                    return true;
                }
            }
        }

        return false;
    }
}