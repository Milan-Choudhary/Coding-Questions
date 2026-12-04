class Solution {
    public int firstMatchingIndex(String s) {
        
        int ans = -1;

        int i = 0;
        int j = s.length() - 1;

        while(i <= j){

            if(s.charAt(i) == s.charAt(j)){
                return i;
            }

            i += 1;
            j -= 1;

        }

        return ans;

    }
}