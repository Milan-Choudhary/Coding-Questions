class Solution {
    public String resultingString(String s) {
        
        Stack<Character> stack = new Stack<>();

        for(int i = 0; i<s.length(); i++){

            if(stack.isEmpty()){
                stack.push(s.charAt(i));
            }
            else{

                int val = stack.peek() - 'a';
                int val2 = s.charAt(i) - 'a';

                if(Math.abs(val-val2) == 1 || Math.abs(val-val2) == 25){
                    stack.pop();
                }
                else{
                    stack.push(s.charAt(i));
                }

            }

        }

        StringBuilder sb = new StringBuilder();

        while(stack.size() > 0){

            sb.append(stack.pop());

        }

        return sb.length() > 0 ? sb.reverse().toString() : "";


    }
}