package Queues;
import java.util.*;
import java.util.concurrent.LinkedTransferQueue;
public class Queue {

    // Queue using LinkedList
    static class Queue1 {

        static class Node {
            int data;
            Node next;
            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        static Node head = null;
        static Node tail = null;

        boolean isEmpty() {
            return head == null;
        }

        // Add
        void add(int data) {
            Node newNode = new Node(data);

            if (head == null) {
                head = tail = newNode;
                return;
            }

            tail.next = newNode;
            tail = newNode;
        }

        // Remove
        int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            int front = head.data;

            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
            }
            return front;
        }

        // Peek
        int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return head.data;
        }
    }

    // Queue using Circular Array
    static class CircularQueue {

        static int arr[];
        static int size;
        static int rear;
        static int front;

        CircularQueue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        boolean isEmpty() {
            return rear == -1;
        }

        boolean isFull() {
            return (rear + 1) % size == front;
        }

        // Add
        void add(int data) {
            if (isFull()) {
                System.out.println("Queue is full");
                return;
            }

            if (front == -1) {
                front = 0;
            }

            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        // Remove
        int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            int result = arr[front];

            if (front == rear) {
                rear = front = -1;
            } else {
                front = (front + 1) % size;
            }

            return result;
        }

        // Peek
        int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return arr[front];
        }
    }

    // Queue using Two Stacks
    static class Queue2 {

        static Stack<Integer> stack = new Stack<>();
        static Stack<Integer> stack2 = new Stack<>();

        boolean isEmpty() {
            return stack.isEmpty();
        }

        // Add
        void add(int data) {
            while (!stack.isEmpty()) {
                stack2.push(stack.pop());
            }

            stack.push(data);

            while (!stack2.isEmpty()) {
                stack.push(stack2.pop());
            }
        }

        // Remove
        int remove() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return stack.pop();
        }

        // Peek
        int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return stack.peek();
        }
    }

    // Stack using Two Queues
    static class Queue3 {

        static java.util.Queue<Integer> q1 = new LinkedList<>();
        static java.util.Queue<Integer> q2 = new LinkedList<>();

        boolean isEmpty() {
            return q1.isEmpty();
        }

        // Push
        void push(int data) {
            q2.add(data);

            while (!q1.isEmpty()) {
                q2.add(q1.remove());
            }

            java.util.Queue<Integer> temp = q1;
            q1 = q2;
            q2 = temp;
        }

        // Pop
        int pop() {
            if (isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }

            return q1.remove();
        }

        // Peek
        int peek() {
            if (isEmpty()) {
                System.out.println("Stack is empty");
                return -1;
            }

            return q1.peek();
        }
    }

    // First Non-Repeating Character in a Stream
    void printNonRepeating(String str) {

        int freq[] = new int[26];

        java.util.Queue<Character> q = new LinkedList<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            q.add(ch);
            freq[ch - 'a']++;

            while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
                q.remove();
            }

            if (q.isEmpty()) {
                System.out.print(-1 + " ");
            } else {
                System.out.print(q.peek() + " ");
            }
        }

        System.out.println();
    }


    //interleve two queue
    public static void interLeave(java.util.Queue<Integer> q2) {
        java.util.Queue<Integer> firstHalf= new LinkedList<>();
        int size=q2.size();
        for(int i=0; i<size/2; i++){
            firstHalf.add(q2.remove());
        }
        while(!firstHalf.isEmpty()){
            q2.add(firstHalf.remove());
            q2.add(q2.remove());
        }
    }

    // Queue Reversal
    public static void reverse(java.util.Queue<Integer> q2) {
        Stack<Integer> s = new Stack<>();
        while(!q2.isEmpty()){
            s.push(q2.remove());
        }
        while(!s.isEmpty()){
            q2.add(s.pop());
        }
    }

    //Dequeue->deletion , enqueue->insertion
    //Deque ->Double ended queue
    static class  s{
        java.util.Deque<Integer> deque=new LinkedList<>();
        void push(int data){
            deque.addLast(data);
        }
        public int pop(){
            return deque.removeLast();
        }
        public int peek(){
            return deque.getLast();
        }
    }

    static class Queue4{
        java.util.Deque<Integer> q1 = new LinkedList<>();
        public void add(int data){
            q1.addLast(data);
        }
        public int remove(){
            return q1.removeFirst();
        }
        public int peek(){
            return q1.getFirst();
        }
    }
    // Main Method
    void main() {
        // Queue using Java Collection
        java.util.Queue<Integer> q1 = new ArrayDeque<>();
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        q1.remove();
        q1.remove();
        q1.add(10);
        q1.add(11);
        System.out.println(q1);
        // Stack using Two Queues
        Queue3 q3 = new Queue3();
        q3.push(1);
        q3.push(2);
        q3.push(3);
        System.out.println("Pop: " + q3.pop());
        System.out.println("Peek: " + q3.peek());
        // First Non-Repeating Character
        Queue obj = new Queue();
        obj.printNonRepeating("aabccxb");
        java.util.Queue<Integer> q2 = new LinkedTransferQueue<>();
        q2.add(1);
        q2.add(2);
        q2.add(3);
        q2.add(4);
        q2.add(5);
        q2.add(6);
        q2.add(7);
        q2.add(8);
//        interLeave(q2);
        //print Q2
//        while (!q2.isEmpty()) {
//            System.out.print(q2.remove()+" ");
//        }
//        System.out.println();
        System.out.println(q2) ;
        reverse(q2);
        while (!q2.isEmpty()) {
            System.out.print(q2.remove()+" ");
        }
        System.out.println();
        java.util.Deque<Integer> deque = new LinkedList<>();
        deque.addFirst(1);
        deque.addFirst(2);
        deque.addFirst(3);
        deque.addLast(9);
        System.out.println(deque);
        deque.removeFirst();
        deque.removeLast();
        System.out.println(deque);
        System.out.println(deque.getFirst());
        System.out.println(deque.getLast());
        s S=new s();
        S.push(1);
        S.push(2);
        S.push(3);
        System.out.println("peek= "+ S.peek());
        System.out.println(S.pop());
        System.out.println(S.pop());
        System.out.println(S.pop());
        Queue4 q4 = new Queue4();
        q4.add(1);
        q4.add(2);
        q4.add(3);
        System.out.println("PEEK="+q4.peek());
        System.out.println(q4.remove());
        System.out.println(q4.remove());
        System.out.println(q4.remove());
    }
}