import java.util.*;

public class class27Linkedlist {
    Node head;
    private int size;

    class27Linkedlist(){
        this.size=0;
    }
    class Node{//creating the node 
        String data;
        Node next;

        //contrucor
        Node(String data){
            this.data=data;
            this.next=null;
            size++;
        }
        

    }
    //add at first
    public void Addfirst(String data){
        Node newnode = new Node(data);
        if (head==null) {
            head=newnode;
            return;
        }
        newnode.next=head;
        head=newnode;
    }
    //add at last
    public void Addlast(String data){
        Node newnode=new Node(data);
        if (head==null) {
            head=newnode;
            return;
        }
        Node curNode = head;
        while (curNode.next!=null) {
            curNode=curNode.next;
        }
        curNode.next=newnode;
    }

    //print 
    public void Pnode(){
        if (head==null) {
            System.out.println("list is empty");
            return;
        }

        Node curNode = head;
        while (curNode!=null) {
            System.out.print(curNode.data+"->");
            curNode=curNode.next;
        }
        System.out.println("null");
    }

    //for delete fist
    public void deletefirst(){
        if (head==null) {
            System.out.println("the list is empty");
            return;
        }
        size--;
        head=head.next;
    }

    //for delete last 
    public void deletelast(){
        if (head==null) {
            System.out.println("the list is empty");
            return;
        }
        size--;
        if (head.next==null) {
            head=null;
            return;
        }
        Node curNode = head;
        Node lastNode=head.next;//head.next =null the last node is null so
        while (lastNode.next!=null) {//the null.next is error 
            lastNode=lastNode.next;
            curNode=curNode.next;
        }
        curNode.next=null;//this can't written as  latnode=null;
    }
    public int getsize(){
        return size;
    }
    public static void main(String[] args) {
        class27Linkedlist list = new class27Linkedlist();// it should be file name it is like calling
        list.Addfirst("a");
        list.Addfirst("b");// for add first
        list.Addlast("c");
        list.Pnode();

        list.Addlast("hi");//for add last
        list.Pnode();

        list.deletefirst();
        list.Pnode();

        list.deletelast();
        list.Pnode();

        System.out.println(list.getsize());

        
    }

    //here only the main lisnked list using in build in function
    // public static void main(String[] args) {
    //     LinkedList<String> Llist=new LinkedList<String>();

    //     Llist.addFirst("a");
    //     Llist.addFirst("b");
    //     Llist.addLast("c");
    //     System.out.println(Llist);
    //     Llist.add("d");//here by default add last 
    //     System.out.println(Llist);


    //     // for the size 
    //     System.out.println(Llist.size());

    //     //print like a list form  
    //     for(int i=0;i<Llist.size();i++){
    //         System.out.print(Llist.get(i)+"->");
    //     }
    //     System.out.print("null");


    //     //for serach 
    //     for(int i=0;i<Llist.size();i++){
    //         if (Llist.get(i)=="c") {
    //             System.out.println("\n"+i);//it shows the index
    //         }
    //     }

    //     // //for deletefrist
    //     // Llist.removeFirst();
    //     // System.out.println(Llist);

    //     // //for the deletelast
    //     // Llist.removeLast();
    //     // System.out.println(Llist);


    //     //for delete the particular index
    //     System.out.println(Llist);
    //     Llist.remove(2);
    //     System.out.println(Llist);
    // }

}
