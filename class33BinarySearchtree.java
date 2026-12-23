import java.lang.reflect.Array;
import java.util.ArrayList;

public class class33BinarySearchtree {
    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;//for the left and riight they will be by default null only 
        }
    }
    public static Node insert(Node root,int val){
        if (root == null) {//here the first val has been insrerted to the root node 
            root=new Node(val);
            return root;
        }

        if (root.data>val) {
            root.left=insert(root.left, val);//insert the left sub tree
        }else{
            root.right=insert(root.right, val);//for the right side
        }
        return root;
    }

    //to verify it is corrct or not call inorder 
    public static void Inorder(Node root){
        if (root==null) {
            return;
        }
        Inorder(root.left);
        System.out.print(root.data+" ");
        Inorder(root.right);
    }

    //for the search this below class 
    public static boolean Search(Node root,int key){//time complexity is O(H)
        if (root==null) {
            return false;
        }
        if (root.data>key) {
            return Search(root.left, key);//left sub tree
        }else if (root.data<key) {
            return Search(root.right, key);//for the right tree
        }else {
            return true;
        }
    }

    //for to delete the node total 3 cases 
    public static Node Delete(Node root,int val){
        if (root==null) {
            return null;
        }

        if (root.data>val) {
            root.left=Delete(root.left, val);
        }else if (root.data<val) {
            root.right=Delete(root.right, val);
        }else{//here root.data==val
            //here the case 1 for lead node
            if (root.left==null && root.right==null) {
                return null;
            }
            
            //case 2 for the any one child 
            if (root.left==null) {
                return root.right;
            }else if (root.right==null) {
                return root.left;
            }

            //for the case3 the two childs 
            Node IS=InoerderSuccssor(root.right);
            root.data=IS.data;
            root.right =Delete(root.right, IS.data);

            

        }
        return root;
    }
    public static Node InoerderSuccssor(Node root){//here there is no case of the root==null becouse in the above 6th line there is alredy right so tehre is only left in tehn while loop 
        while (root.left!=null) {
            root=root.left;
        }
        return root;
    }

    //for to print th evalues in tnee ranege 
    public static void Pir(Node root,int x,int y){
        if (root==null) {
            return;
        }
        if (root.data>=x && root.data<=y) {
            Pir(root.left,x,y);
            System.out.print(root.data+" ");
            Pir(root.right,x,y);
        }else if (root.data>=y) {
            Pir(root.left,x,y);
        }else{
            Pir(root.right,x,y);
        }
    }

    //for the root to leaf node of all 
    public static void P2l(Node root,ArrayList<Integer> path){//here path is the name of the array
        if (root==null) {
            return;
        }
        path.add(root.data);

        //to check leaf
        if (root.left==null && root.right==null) {
            printPath(path);
        }else{//for the non leaf nodes 
            P2l(root.left, path);
            P2l(root.right, path);
        }  

        path.remove(path.size()-1);
    }
    public static void printPath(ArrayList<Integer> path){
        for(int i=0;i<path.size();i++){
            System.out.print(path.get(i)+"->");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Main method implementation
        int values[]={5,1,3,4,2,7};
        Node root=null;

        for(int i=0;i<values.length;i++){
            root=insert(root, values[i]);
        }
        //call inorder
        Inorder(root);
        System.out.println();//for the next line 

        // //call the function with a search 
        // if (Search(root, 8)) {
        //     System.out.println("found");
        // }else{
        //     System.out.println("not found");
        // }

        // //call the delete function
        // Delete(root, 4);
        // Inorder(root);

        // Pir(root, 2, 5);

        P2l(root,new ArrayList<>());

        
    }
}
