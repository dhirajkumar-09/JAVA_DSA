package Link_List_Part_2;
import java.util.*;
public class linklist2 {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }


    public static Node head;
    public static Node tail;
    public static int size = 0;

    // Cycle Detection (Floyd's Algorithm)
    public boolean is_Circular() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    // Remove Cycle
    public static void removeCycle() {
        Node slow = head;
        Node fast = head;
        boolean cycle = false;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                cycle = true;
                break;
            }
        }

        if (cycle == false) {
            return;
        }
        // Find meeting point
        slow = head;
        Node pre = null;
        // Special case: cycle starts at head
        if (slow == fast) {
            while (fast.next != slow) {
                fast = fast.next;
            }
            fast.next = null;
            return;
        }
        while (slow != fast) {
            pre = fast;
            slow = slow.next;
            fast = fast.next;
        }
        pre.next = null;
    }

    // Collections Framework
    public class Classroom {
    }
    // Find Mid
    private Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    // Merge Two Sorted Linked Lists
    private Node merge(Node head1, Node head2) {
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        return mergedLL.next;
    }
    // Merge Sort
    public Node mergesort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node mid = getMid(head);

        // Left and Right Merge Sort
        Node rightHead = mid.next;
        mid.next = null;

        Node newleft = mergesort(head);
        Node newright = mergesort(rightHead);

        return merge(newleft, newright);
    }

    // Add First (for custom Linked List)
    public static void addFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            size++;
            return;
        }

        newNode.next = head;
        head = newNode;
        size++;
    }

    // Print Custom Linked List
    public static void print() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    void main() {

        // Cycle Detection
        head = new Node(1);
        Node temp = new Node(2);
        head.next = temp;
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = temp;

        System.out.println(is_Circular());

        removeCycle();

        System.out.println(is_Circular());

        // Collections Framework
        LinkedList<Integer> list = new LinkedList<>();

        // Add
        list.addLast(1);
        list.addFirst(2);
        list.add(3);

        System.out.println(list);

        // Remove
        list.removeLast();
        list.removeLast();

        System.out.println(list);

        // Custom Linked List for Merge Sort
        head = null;
        tail = null;
        size = 0;

        addFirst(1);
        addFirst(2);
        addFirst(3);

        print();

        head = mergesort(head);

        print();
    }
}