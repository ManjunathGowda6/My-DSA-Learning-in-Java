import java.util.ArrayList;
import java.util.Stack;
import java.util.*;

public class class30stack {
    // //this is in stack in linked list
    // static class Node {
    //     int data;
    //     Node next;

    //     public Node(int data) {
    //         this.data = data;
    //         next = null;
    //     }
    // }

    // static class Stack {
    //     public static Node head;

    //     public static boolean isempty() {
    //         return head == null;//here if it true it return true if it is false then retuen false
    //     }

    //     public static void push(int data) {
    //         Node newnode = new Node(data);
    //         if (isempty()) {
    //             head = newnode;
    //             return;
    //         }
    //         newnode.next = head;
    //         head = newnode;
    //     }

    //     public static int pop() {
    //         if (isempty()) {
    //             return -1;
    //         }
    //         int top = head.data;
    //         head = head.next;
    //         return top;
    //     }

    //     public static int peek() {
    //         if (isempty()) {
    //             return -1;
    //         }
    //         return head.data;
    //     }
    // }   // Stack ends here


    // //satck in the arraylist 
    //  static class Stack{
    //     ArrayList<Integer> list=new ArrayList<Integer>();
    //     public boolean isempty(){
    //         return list.size()==0;
    //     }
    //     //push
    //     public void push(int data){
    //         list.add(data);
    //     }
    //     //pop
    //     public int pop(){
    //         if (isempty()) {
    //             return -1;
    //         }
    //         int top=list.get(list.size()-1);
    //         list.remove(list.size()-1);
    //         return top;
    //     }
    //     public int peek(){
    //         if (isempty()) {
    //             return -1;
    //         }
    //         return list.get(list.size()-1);
    //     }
    // }

    // public static void main(String[] args) {
    //     // //this main function is used for the botth arraylist and the linbkedlist in the stack
    //     // Stack s = new Stack();
    //     // s.push(1);
    //     // s.push(2);
    //     // s.push(3);
    //     // s.push(4);

    //     // while (!s.isempty()) {
    //     //     System.out.println(s.peek());
    //     //     s.pop();
    //     // }
    //     // System.out.println(s.peek());


    //     //implement the stack in tehn ajava collection framework 
    //     // all the packeges in the java.util.*;

    //     //the use of the java collectiobn framework is that all are in built lib
    //     Stack<Integer> s=new Stack<>();
    //     s.push(1);
    //     s.push(2);
    //     s.push(3);
    //     s.push(4);

    //     while (!s.isEmpty()) {
    //         System.out.println(s.peek());
    //         s.pop();
    //     }
    //     System.out.println(s.peek());
    // }


    // //now questions
    // //push an element to the bottom of stack
    // public static void Pushatbuttom(int data,Stack<Integer> s){
    //     if (s.isEmpty()) {
    //         s.push(data);
    //         return;
    //     }

    //     int top=s.pop();
    //     Pushatbuttom(data, s);
    //     s.push(top);
    // }
    // public static void main(String[] args) {
    //     Stack<Integer> s=new Stack<>();
    //     s.push(1);
    //     s.push(2);
    //     s.push(3);
        
    //     Pushatbuttom(4, s);

    //     while (!s.isEmpty()) {
    //         System.out.println(s.peek());
    //         s.pop();
    //     }
    //     System.out.println(s.peek());
    // }


    //reverse the stack 
    public static void Pushatbuttom(int data,Stack<Integer> s){
        if (s.isEmpty()) {
            s.push(data);
            return;
        }

        int top=s.pop();
        Pushatbuttom(data, s);
        s.push(top);
    }

    public static void Reversal(Stack<Integer> s){
        if (s.isEmpty()) {
            return;
        }
        int top = s.pop();
        Reversal(s);
        Pushatbuttom(top, s);
    }
    public static void main(String[] args) {
        Stack<Integer> s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        //call the function
        Reversal(s);

        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
        System.out.println(s.peek());
    }
}