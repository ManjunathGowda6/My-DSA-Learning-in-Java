public class class28Linkedlist2 {
    //i cpoied this from prevous class to perform the reversal of the linked list
    //only the function reversaliterate is created as new
    //to reversal of thr linked list 
    Node head;
    private int size;

    class28Linkedlist2(){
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
    public void Reversaliterate(){
        if (head==null || head.next==null) {
            return;
        }
        Node preNode1=head;
        Node currNode1=head.next;
        while (currNode1!=null) {
            Node nextNode1=currNode1.next;
            currNode1.next=preNode1;
            //update the value for the next loop 
            preNode1=currNode1;
            currNode1=nextNode1;
        }
        //when the loop comes at final 
        head.next=null;
        head=preNode1;
    }
    public Node Recursivereversal(Node head){
        if (head==null || head.next==null) {
            return head; 
        }
        Node newhead=Recursivereversal(head.next);
        head.next.next=head;
        head.next=null;

        return newhead;

    }
    public static void main(String[] args) {
        class28Linkedlist2 list = new class28Linkedlist2();// it should be file name it is like calling
        list.Addfirst("a");
        list.Addfirst("b");// for add first
        list.Addlast("c");
        list.Pnode();

        list.Addlast("hi");//for add last
        list.Pnode();

        // list.deletefirst();
        // list.Pnode();

        // list.deletelast();
        // list.Pnode();

        System.out.println(list.getsize());

        // list.Reversaliterate();
        // list.Pnode();

        list.head=list.Recursivereversal(list.head);
        list.Pnode();

       

        
    }
}
