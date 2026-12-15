class Solution {
    public boolean isValid(String s) {
        LinkedList<Integer> parentheseList = new LinkedList<>();

        char[] arrChar = s.toCharArray();

        Deque<Character> stack = new ArrayDeque<>();
        

        for(char c : arrChar){ //"[{[   ]}"
            if(c == '('){
                stack.push(')');
            } else if(c == '['){
                stack.push(']');
            } else if(c == '{'){
                stack.push('}');
            } else if(stack.isEmpty() || stack.pop() != c){
                return false;
            }
        }
        return stack.isEmpty();
    }
}
