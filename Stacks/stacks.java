package Stacks;
import java.util.*;
public class stacks {

    static class Stack {
        static ArrayList<Integer> list = new ArrayList<>();

        public static boolean isEmpty() {
            return list.size() == 0;
        }

        // Push
        public static void push(int data) {
            list.add(data);
        }

        // Pop
        public static int pop() {
            if (isEmpty()) {
                return -1;
            }

            int top = list.get(list.size() - 1);
            list.remove(list.size() - 1);
            return top;
        }

        // Peek
        public static int print() {
            if (isEmpty()) {
                return -1;
            }
            return list.get(list.size() - 1);
        }
    }

    // Stack using LinkedList
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Stack2 {
        static Node head = null;

        public static boolean isEmpty() {
            return head == null;
        }

        // Push
        public static void push(int data) {
            Node newNode = new Node(data);

            if (isEmpty()) {
                head = newNode;
                return;
            }

            newNode.next = head;
            head = newNode;
        }

        // Pop
        public static int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = head.data;
            head = head.next;
            return top;
        }

        // Peek
        public static int print() {
            if (isEmpty()) {
                return -1;
            }
            return head.data;
        }
    }


    // Push at the bottom of stack
    public static void pushatbottom(java.util.Stack<Integer> stack2, int data) {
        if (stack2.isEmpty()) {
            stack2.push(data);
            return;
        }
        int top = stack2.pop();
        pushatbottom(stack2, data);
        stack2.push(top);
    }


    //Reverse a String using a stack
    public static String reverse_string(String str) {
        java.util.Stack<Character> stack3 = new java.util.Stack<>();
        int idx=0;
        while (idx<str.length()) {
            stack3.push(str.charAt(idx));
            idx++;
        }
        StringBuilder stringBuilder = new StringBuilder("");
        while (!stack3.isEmpty()) {
            char curr=stack3.pop();
            stringBuilder.append(curr);
        }
        return stringBuilder.toString();
    }


    // Reverse a Stack
    public static void reverse_stack(java.util.Stack<Integer> s) {
        if(s.isEmpty()){
            return;
        }
        int top = s.pop();
        reverse_stack(s);
        pushatbottom(s,top);
    }
    public static void printStack(java.util.Stack<Integer> s) {
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
    }


    // Stock Span Problem
    public static void stackspan(int stocks[], int span[]) {
        java.util.Stack<Integer> stack12 = new java.util.Stack<>();
        span[0] = 1;
        stack12.push(0);
        for (int i = 1; i < stocks.length; i++) {
            int cuurprice = stocks[i];
            while (!stack12.isEmpty() &&
                    stocks[stack12.peek()] <= cuurprice) {
                stack12.pop();
            }
            if (stack12.isEmpty()) {
                span[i] = i + 1;
            } else {
                int prevHigh = stack12.peek();
                span[i] = i - prevHigh;
            }
            stack12.push(i);
        }
    }


    //Next grater element

    void main() {
        // Stack using ArrayList
//        Stack stack = new Stack();
//        stack.push(1);
//        stack.push(2);
//        stack.push(3);
//
//        while (!stack.isEmpty()) {
//            System.out.println(stack.print());
//            stack.pop();
//        }


        // Stack using LinkedList
//        Stack2 stack2 = new Stack2();
//
//        stack2.push(1);
//        stack2.push(2);
//        stack2.push(3);
//
//        while (!stack2.isEmpty()) {
//            System.out.println(stack2.print());
//            stack2.pop();
//        }

        //
//        java.util.Stack<Integer> stack2 = new java.util.Stack<>();
//        stack2.push(1);
//        stack2.push(2);
//        stack2.push(3);
//        pushatbottom(stack2, 9);
//        while (!stack2.isEmpty()) {
//            System.out.println(stack2.peek());
//            stack2.pop();
//        }
//        pushatbottom(stack2, 9);

//        String str="abc";
//        String stringbuilder = reverse_string(str);
//        System.out.println(stringbuilder);
//
//        java.util.Stack<Integer> s = new java.util.Stack<>();
//        s.push(1);
//        s.push(2);
//        s.push(3);
//        reverse_stack(s);
//        printStack(s);

        int stocks[]={100,80,60,70,60,85,100};
        int span[]=new int[stocks.length];
        stackspan(stocks,span);
        for(int i=0;i<stocks.length;i++){
            System.out.print(span[i]+" ");
        }
        System.out.println();
        int arr[]={6,8,0,1,3};
        java.util.Stack<Integer> stack4 = new java.util.Stack<>();
        int nextGreater[]=new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){
           //while loop
            while(!stack4.isEmpty() && arr[stack4.peek()]<=arr[i]){
                stack4.pop();
            }
           //if-else
            if(stack4.isEmpty()){
                nextGreater[i]=-1;
            }else{
                nextGreater[i]=arr[stack4.peek()];
            }
           //push in stack4
            stack4.push(i);
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(nextGreater[i]+" ");
        }
        System.out.println();
    }
}