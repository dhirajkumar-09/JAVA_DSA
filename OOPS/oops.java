package OOPS;

public class oops {
    class REctangle{
        int a;
        int b;
        REctangle(int a,int b){
            this.a=a;
            this.b=b;
        }
        int area(){
            return this.a*this.b;
        }
        int perimeter(){
            return this.a*this.b;
        }
    }

    class Student{
        String name;
        int age;
        Student(String name,int age){
            this.name=name;
            this.age=age;
        }
        String Detail(){
            return this.name+" "+this.age;
        }
    }

    class BankAccount {
        private int balance;
        void deposit(int amount) { if (amount > 0) balance += amount; }
        void withdraw(int amount) {
            if (amount > 0 && amount <= balance) balance -= amount;
        }
        int getBalance() { return balance; }
    }

    void main(){
        REctangle r1=new REctangle(10,20);
        System.out.println(r1.area());
        Student s1=new Student("Ram",23);
        System.out.println(s1.Detail());
        BankAccount b1=new BankAccount();
        b1.deposit(10);
        b1.withdraw(10);
        System.out.println(b1.getBalance());
    }
}
