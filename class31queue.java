import java.util.*;
public class class31queue {
    // //implemention of queue in arrray with fixed size
    // static class Queue{
    //     static int arr[];
    //     static int size;
    //     static int rear=-1;
    //     //size
    //     Queue(int n){//comtractor
    //         arr=new int[n];
    //         this.size= n;
    //     }
    //     public static boolean isEmpty(){
    //         return rear==-1;
    //     }

    //     //add (enque)
    //     public static void add(int data){
    //         if (rear==size-1) {
    //             System.out.println("queue is full");
    //             return;
    //         }
    //         rear++;
    //         arr[rear]=data;
    //     }
    //     public static int remove(){
    //         if (isEmpty()) {
    //             System.out.println("queue is empty");
    //             return -1;
    //         }
    //         int front=arr[0];
    //         for(int i=0;i<rear;i++){//time complexity is O(n)
    //             arr[i]=arr[i+1];
    //         }
    //         rear--;
    //         return front;
    //     }
    //     public static int peek(){
    //         if (isEmpty()) {
    //             System.out.println("queue is empty");
    //             return -1;
    //         }
        
    //         return arr[0];
    //     }

    // }
    // public static void main(String[] args) {
    //     Queue q=new Queue(5);
    //     q.add(1);
    //     q.add(2);
    //     q.add(3);

    //     while (!q.isEmpty()) {
    //         System.out.println(q.peek());
    //         q.remove();
    //     }
    // }


    //implemation of the circular queue 
    // //implemention of queue in arrray with fixed size
    // static class Queue{
    //     static int arr[];
    //     static int size;
    //     static int rear=-1;
    //     static int front=-1;
    //     //size
    //     Queue(int n){//comtractor
    //         arr=new int[n];
    //         this.size= n;
    //     }
    //     public static boolean isEmpty(){
    //         return rear==-1 && front ==-1;
    //     }

    //     public static boolean full(){
    //         return (rear+1)%size==front;
    //     }

    //     //add (enque)
    //     public static void add(int data){
    //         if (full()) {
    //             System.out.println("queue is full");
    //             return;
    //         }
    //         if (front==-1) {
    //             front=0;
    //         }
    //         rear=(rear+1)%size;
    //         arr[rear]=data;
    //     }
    //     //delete dequeue O(1)
    //     public static int remove(){
    //         if (isEmpty()) {
    //             System.out.println("queue is empty");
    //             return -1;
    //         }
    //         int result=arr[front];
    //         //there is an singl element 
    //         if (rear==front) {
    //             rear=front=-1;
    //         }else{
    //             front=(front+1)%size;
    //         }
    //         return result;
    //     }
    //     public static int peek(){
    //         if (isEmpty()) {
    //             System.out.println("queue is empty");
    //             return -1;
    //         }
        
    //         return arr[front];
    //     }

    // }
    // public static void main(String[] args) {
    //     Queue q=new Queue(5);
    //     q.add(1);
    //     q.add(2);
    //     q.add(3);
    //     q.add(4);
    //     q.add(5);
    //     System.out.println( q.remove());//here removed is 1
    //     q.add(6);
    //     System.out.println(q.remove());//here re,oved is 2
    //     q.add(7);

    //     while (!q.isEmpty()) {
    //         System.out.println(q.peek());
    //         q.remove();
    //     }
    // }



    // //implement the queue in the liked list 

    // static class Node{//here static is very imp other wise error
    //     int data;
    //     Node next;

    //     Node(int data){
    //         this.data=data;
    //         next=null;// tilll from starting is the inlization like that 
    //     }
    // }
    // static class Queue{
    //     static Node head=null;
    //     static Node tail=null;
        
    //     public static boolean isEmpty(){
    //         return head==null && tail ==null;
    //     }

    //     //add (enque)
    //     public static void add(int data){
    //         Node newNode =new Node(data);
    //         if (tail==null) {
    //             tail=head=newNode;
    //             return;
    //         }
            
    //         tail.next=newNode;
    //         tail=newNode;
    //     }
    //     //delete dequeue O(1)
    //     public static int remove(){
    //         if (isEmpty()) {
    //             System.out.println("queue is empty");
    //             return -1;
    //         }
    //         int front=head.data;
    //         if (head==tail) {//single element in the linkedlist
    //             tail=null;
    //         }
    //         head=head.next;

    //         return front;
    //     }
    //     public static int peek(){
    //         if (isEmpty()) {
    //             System.out.println("queue is empty");
    //             return -1;
    //         }
        
    //         return head.data;
    //     }

    // }
    // public static void main(String[] args) {
    //     Queue q=new Queue();//here no size becouse linked list dows't have a fixed size like array
    //     q.add(1);
    //     q.add(2);
    //     q.add(3);
    //     q.add(4);
    //     q.add(5);
        
    //     while (!q.isEmpty()) {
    //         System.out.println(q.peek());
    //         q.remove();
    //     }
    // }



    // //queue using java collection framework
    // public static void main(String[] args) {
    //     // Queue q=new Queue();//here no size becouse linked list dows't have a fixed size like array
    //     // Queue<Integer> q=new LinkedList<>();//here why the instaed of Queue there is linkedlist becouse queue implemented using the linkedlist or arrayDeque so queue is a interface here
    //     Queue<Integer> q=new ArrayDeque<>();// read the above statement 
    //     q.add(1);
    //     q.add(2);
    //     q.add(3);
    //     q.add(4);
    //     q.add(5);
        
    //     while (!q.isEmpty()) {
    //         System.out.println(q.peek());
    //         q.remove();
    //     }
    // }



    //implement the queue using the two(2) stacks 
    static class Queue{
        static Stack<Integer> s1=new Stack<>();
        static Stack<Integer> s2=new Stack<>();

        public static boolean isEmpty(){
            return s1.isEmpty();
        }
        public static void add(int data){
            while(!s1.isEmpty()) {//here while it should run repeatedly don't put if 
                s2.push(s1.pop());
            }
            s1.push(data);

            while(!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }
        public static int remove(){
            if (isEmpty()) {
                System.out.println("queue is empty");
                return -1;
            }
            return s1.pop();
        }
        public static int peek(){
            if (isEmpty()) {
                System.out.println("queue is empty");
                return -1;
            }
            return s1.peek();
        }
    }
    public static void main(String[] args) {
        Queue q=new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        
        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }


}
