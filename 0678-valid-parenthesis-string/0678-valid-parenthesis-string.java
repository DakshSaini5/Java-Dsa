class Solution {
    public boolean checkValidString(String s) {
        Deque <Integer> openBracket = new ArrayDeque<>();
        Deque <Integer> star = new ArrayDeque<>();
        
        if(s.isEmpty()) return false;

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(ch == '('){
                openBracket.push(i);
            }
            else if(ch == '*'){
                star.push(i);
            }
            
            else{
                if(!openBracket.isEmpty()){
                    openBracket.pop();
                }
                else if(!star.isEmpty()){
                    star.pop();
                }
                else{
                    return false;
                }
            }
        }
            while(!openBracket.isEmpty() && !star.isEmpty()){
                if(openBracket.peek() < star.peek()){
                    openBracket.pop();
                    star.pop();
                }
                else{
                    return false;
                }
            }
            return openBracket.isEmpty();
        }
}