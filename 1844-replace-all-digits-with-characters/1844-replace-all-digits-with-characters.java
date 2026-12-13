class Solution {
    public String replaceDigits(String s) {

        StringBuilder res = new StringBuilder();

        String alphabets = "abcdefghijklmnopqrstuvwxyz";

        for(int i = 0; i<s.length(); i++){

            if(i%2 == 0){
                res.append(s.charAt(i));
            }
            else{

               res.append(alphabets.charAt(((int)(s.charAt(i-1) - 'a') + (s.charAt(i) - '0'))));

            }

        }

        return res.toString();
        
    }
}