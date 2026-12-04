class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack=new ArrayDeque<>();
        if (s.isEmpty()) return true;
        if (s.length()%2!=0){
            return false;
        }
        for (char i:s.toCharArray()) {
            if (i=='('){
                stack.push(')');
            } else if (i=='{') {
                stack.push('}');
            } else if (i=='[') {
                stack.push(']');
            } else{
                if (!stack.isEmpty()){
                    if (i!=stack.peek()){
                        return false;
                    }else {
                        stack.pop();
                    }
                }else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}