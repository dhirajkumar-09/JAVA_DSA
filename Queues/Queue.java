package Queues;
import java.util.*;
public class Queue {
//    static class Node {
//        int data;
//        Node next;
//
//        Node(int data) {
//            this.data = data;
//            this.next = null;
//        }
//    }
//
//    static class Queue1 {
//        static Node head = null;
//        static Node tail = null;
//
//        boolean isEmpty() {
//            return head == null && tail == null;
//        }
//
//        //add ->linklist
//        void add(int data) {
//            Node newNode = new Node(data);
//            if (head == null) {
//                head = tail = newNode;
//                return;
//            }
//            tail.next = newNode;
//            tail = newNode;
//        }
//
//
//        //Remove ->linklist
//        static int arr[];
//        static int size;
//        static int rear;
//        static int front;
//
//        Queue1(int n) {
//            arr = new int[n];
//            size = n;
//            rear = -1;
//            front = -1;
//        }

//        public static boolean isEmpty(){
//            return rear==-1;
//        }
//        boolean isEmpty(){
//            return rear==-1 && front==-1;
//        }
//        boolean isFull(){
//            return (rear+1)%size==front;
//        }
        //Add  -> Circular Queue
//        void add(int data){
//            if(isFull()){
//                System.out.println("Queue is full");
//                return;
//            }
//            if(front==-1){
//                front=0;      // shifts from 1 position
//            }
//            rear=(rear+1)%size;  // it becomes new front
//            arr[rear]=data;
//        }

        //remove-> linklist
//        int remove() {
//            if (isEmpty()) {
//                System.out.println("Queue is empty");
//                return -1;
//            }
//            int front=head.data;
//            //SIngle element
//            if(tail==head){
//                tail=head=null;
//            }else{
//                head=head.next;
//            }
//            return front;
//        }
        //Remove -> Circular Queue
//        int remove(){
//            if(isEmpty()){
//                System.out.println("Queue is empty");
//                return -1;
//            }
//            int result=arr[front];
//            if(front==rear){
//                rear=front=-1;
//            }else{
//                front=(front+1)%size;
//            }
//            return result;
//        }


        //add
//        void add(int x){
//            if(size==arr.length-1){
//                System.out.println("Queue is full");
//                return;
//            }
//            rear++;
//            arr[rear]=x;
//        }
        //remove element
//        int remove(){
//            if(isEmpty()){
//                System.out.println("Queue is empty");
//                return -1;
//            }
//            int front=arr[0];
//            for(int i=0; i<rear; i++){
//                arr[i]=arr[i+1];
//            }
//            rear=rear-1;
//            return front;
//        }
//        Peek element
//        int peek(){
//            if(isEmpty()){
//                System.out.println("Queue is empty");
//                return -1;
//            }
//            return arr[front];
//        }
//    }
        //peek element ->linklist
//        int peek() {
//            if (isEmpty()) {
//                System.out.println("Queue is empty");
//                return -1;
//            }
//            return head.data;
//        }

    static class Queue2{

        static Stack<Integer> stack = new Stack<>();
        static Stack<Integer> stack2 = new Stack<>();
        boolean isEmpty(){
            return stack.isEmpty();
        }
        //add-> by two stack
        void add(int data){
            while(!stack.isEmpty()){
                stack2.push(stack.pop());
            }
            stack.push(data);
            while(!stack2.isEmpty()){
                stack.push(stack2.pop());
            }
        }
        //remove-> by two stack
        int remove(){
            if(isEmpty()){
                System.out.println("queue is empty");
                return -1;
            }
            return stack.pop();
        }
        //peek-> by two stacks
        int peek(){
            if(isEmpty()){
                System.out.println("queue is empty");
            }
            return stack.peek();
        }

    }

    void main(){
//        Queue1 q1=new Queue1(10);
//        q1.add(1);
//        q1.add(2);
//        q1.add(3);
//        q1.add(4);
//        q1.remove();
//        q1.remove();
//        q1.add(10);
//        while(!q1.isEmpty()){
//            System.out.print(q1.peek()+" ");
//            q1.remove();
//        }
//        System.out.println();
//        java.util.Queue<Integer> q=new LinkedList<>();
        java.util.Queue<Integer> q1=new ArrayDeque<>();
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        q1.remove();
        q1.remove();
        q1.add(10);
        q1.add(11);
        System.out.println(q1);
    }
}