package Queues;
import java.util.*;
public class Queue {
    static class Queue1{
        static int arr[];
        static int size;
        static int rear;

        Queue1(int n){
            arr=new int[n];
            size=n;
            rear=-1;
        }
        public static boolean isEmpty(){
            return rear==-1;
        }
        //add
        void add(int x){
            if(size==arr.length-1){
                System.out.println("Queue is full");
                return;
            }
            rear++;
            arr[rear]=x;
        }
        //remove element
        int remove(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            int front=arr[0];
            for(int i=0; i<rear; i++){
                arr[i]=arr[i+1];
            }
            rear=rear-1;
            return front;
        }
        //Peek element
        int peek(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            return arr[0];
        }
    }
    void main(){
        Queue1 q1=new Queue1(10);
        q1.add(1);
        q1.add(2);
        q1.add(3);
        q1.add(4);
        while(!q1.isEmpty()){
            System.out.print(q1.peek()+" ");
            q1.remove();
        }
        System.out.println();
    }
}