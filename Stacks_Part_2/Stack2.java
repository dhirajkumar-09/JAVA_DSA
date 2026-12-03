package Stacks_Part_2;
import java.util.*;
public class Stack2 {
    //Valid Parenthesis
    public static boolean isvalid(String str){
        java.util.Stack<Character> stack = new java.util.Stack<>();
        char[] arr = str.toCharArray();
        for (int i = 0; i < str.length(); i++) {
            char c=str.charAt(i);
            //opening case
            if(c=='(' ||  c=='[' || c=='{' ) {
                stack.push(c);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
                if(stack.peek()=='(' &&  c==')'|| stack.peek()=='{' && c=='}'|| stack.peek()=='[' && c==']'){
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


    // Duplicate Parenthesis
    public static boolean isDuplicate(String str1){
        java.util.Stack<Character> stack = new java.util.Stack<>();
        for (int i = 0; i < str1.length(); i++) {
            char c = str1.charAt(i);
            //closing
            if(c==')'){
                int count=0;
                while(stack.pop() !='('){
                    count++;
                }
                if(count<1){
                    return true;
                }
            }else{
                stack.push(c);
            }
        }
        return false;
    }
    void main(){
        String str="({})[]";
        System.out.println(isvalid(str));
        String str1="((A+B))";
        String str2="(a-b)";
        System.out.println(isDuplicate(str1));
    }
}
