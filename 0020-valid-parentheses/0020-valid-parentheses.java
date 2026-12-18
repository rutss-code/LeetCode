import java.util.*;
class Solution {
    public boolean isValid(String s) {
         Stack<Character> stack = new Stack<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            }else{
                if(stack.isEmpty()){
                    return false;
                }
                if(s.charAt(i) == ')' && stack.peek() == '('){
                    stack.pop();
                }
                else if(s.charAt(i) == ']' && stack.peek() == '['){
                    stack.pop();
                }
                else if(s.charAt(i) == '}' && stack.peek() == '{'){
                    stack.pop();
                }else{
                    return false;
                }
            }
        }
        if(stack.isEmpty()){
            return true;
        }else{
            return false;
        }
    }
}