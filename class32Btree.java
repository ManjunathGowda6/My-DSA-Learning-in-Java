import java.util.*;
public class class32Btree {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }

    }
    static class BinarayTree{
        static int i=-1;
        public static Node buildTree(int nodes[]) {
            i++;
            if (nodes[i]==-1){//becouse it is empty
                    return null;
            }
            Node newNode=new Node(nodes[i]);
            newNode.left=buildTree(nodes);
            newNode.right=buildTree(nodes); 

            return newNode;
        }
    }
    public static void preOrder(Node root){
        if (root == null) {
            return;
        }
        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public static void Inorder(Node root){
        if (root== null) {
            return;
        }
        Inorder(root.left);
        System.out.print(root.data+" ");//this will like root print
        Inorder(root.right);
    }
    public static void Postorder(Node root){
        if (root == null) {
            return;
        }
        Postorder(root.left);
        Postorder(root.right);
        System.out.print(root.data+" ");
    }
    public static void LevelOreder(Node root){//it was implemnted using queue 
        if (root==null) {
            return;
        }
        Queue<Node> q=new LinkedList<>();//y linked list stuied in the last class queue see there 
        q.add(root);
        q.add(null);

        while (!q.isEmpty()) {
            Node curNode = q.remove();
            if (curNode == null){
                System.out.println();
                if (q.isEmpty()) {
                    break;
                }else{
                    q.add(null);
                }
            }else{
                System.out.print(curNode.data+" ");
                if (curNode.left!=null) {
                    q.add(curNode.left);
                }
                if (curNode.right!=null) {
                    q.add(curNode.right);
                }
            }
        }
    }
    public static int CountNodes(Node root){
        if (root==null) {
            return 0;
        }

        int leftNode =CountNodes(root.left);
        int rightNode = CountNodes(root.right);

        return leftNode+rightNode+1;
    }
    public static int SumNodes(Node root){
        if (root==null) {
            return 0;
        }

        int leftsum =SumNodes(root.left);//here same but change onlty the last 1 to root.data
        int rightsum = SumNodes(root.right);

        return leftsum+rightsum+root.data;
    }
    public static int HeightNode(Node root){
        if (root==null) {//base case is compersally 
            return 0;
        }

        int leftheight = HeightNode(root.left);
        int rightheight = HeightNode(root.right);

        int totalheight = Math.max(leftheight, rightheight)+1;//it is used like maths.max like that key words integrated

        return totalheight;
    }
    public static int Diameter(Node root){
        if (root==null) {
            return 0;
        }
        int Diameter1=Diameter(root.left);
        int Diameter2=Diameter(root.right);
        int Diameter3=HeightNode(root.left)+HeightNode(root.right)+1;//the time complexity is O(N^2)becouse here using the two functions 

        return Math.max(Diameter1,Math.max(Diameter2, Diameter3));
    }
    //here the diameter approch 2 with the time complexity O(N)
    static class Treeinfo{
        int ht;
        int dia;

        Treeinfo(int ht,int dia){
            this.ht=ht;
            this.dia=dia; 
        }
    }
    public static Treeinfo Diameter01(Node root){//here return treeinfo instaed of int 
        if (root == null) {
            // return 0;//here  also error if like this 
            return new Treeinfo(0, 0);
        }
        
        Treeinfo left=Diameter01(root.left);
        Treeinfo right=Diameter01(root.right);

        int totalht = Math.max(left.ht, right.ht)+1;

        int dia1=left.dia;
        int dia2=right.dia;
        int dia3=left.ht+right.ht+1;

        int totaldia=Math.max(dia1,Math.max(dia2, dia3));

        // return totalht,totaldia;// this is the wrong way of retuen it will be error 
        Treeinfo total = new Treeinfo(totalht, totaldia);
        return total;
    }

    public static void main(String[] args) {
        int nodes[]={1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinarayTree tree = new BinarayTree();
        Node root=tree.buildTree(nodes);
        // System.out.println(root.data);
        // preOrder(root);
        // System.out.println();
        // Inorder(root);
        // System.out.println();
        // Postorder(root);
        // System.out.println();
        // LevelOreder(root);

        // System.out.println(CountNodes(root));//calling the count function
        // System.out.println(SumNodes(root));
        // System.out.println(HeightNode(root));

        // System.out.println(Diameter(root));

        System.out.println(Diameter01(root).dia);//it will instaed of the diameter function it will call the diameter01 function and return the value of the diameter
    }//i mean that if the .dia is not there the the output like this class32Btree$Treeinfo@5305068a
}
