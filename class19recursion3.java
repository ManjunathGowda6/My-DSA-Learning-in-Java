import java.lang.reflect.Array;
import java.util.*;
public class class19recursion3 {
    public static void PPer(String s,String permu){
        if (s.length()==0) {
            System.out.println(permu);
            return;
        }
        for(int i=0;i<s.length();i++){
            char currchar = s.charAt(i);
            // use substring for this problem 
            String newstr=s.substring(0, i)+s.substring(i+1);
            PPer(newstr, permu+currchar);
        }
    }
    public static void main(String[] args) {
        String s="abc";
        PPer(s, "");
    }

    
    // //count the total paths in a maze to move from (0,0) to (n,m) 
    // public static int ToPath(int i,int j,int n,int m){
    //     if (i==n-1 || j==m-1) {
    //         return 1;
    //     }
    //     if (i==n || j==m) {
    //         return 0;
    //     }
    //     // to down path
    //     int downpath=ToPath(i+1, j, n, m);
    //     //for right
    //     int rightpath=ToPath(i, j+1, n, m);
    //     return downpath+rightpath;
    // }
    // public static void main(String[] args) {
    //     int n=3 ,m=4;
    //     System.out.println(ToPath(0, 0, n, m));
    // }


    // //place tiles of size 1xm in a floor of size 
    // //have doubt in the question the watch the youtube video 30:25 min
    // public static int PT(int n, int m){
    //     if (n==m) {
    //         return 2;//base case 1
    //     }
    //     if (n<m) {
    //         return 1;//base case2
    //     }


    //     //horizontally
    //     int har=PT(n-1, m);
    //     //vertically 
    //     int ver=PT(n-m, m);
    //     return har+ver;
    // }
    // public static void main(String[] args) {
    //     int n=4,m=2;
    //     System.out.println(PT(n,m));
    // }



    // //find the no of ways in which can invite n people to your party single and the pairs
    // public static int GP(int n){
    //     if (n<=1) {// here why <=1 becouse the in the pairs there is n-2 so then it becomes 0 so that
    //         return 1;
    //     }

    //     //for single 
    //     int single = GP(n-1);
    //     //for pair
    //     int pair =(n-1)* GP(n-2);
    //     return single+ pair;
    // }
    // public static void main(String[] args) {
    //     int n=4;
    //     System.out.println(GP(n));
    // }


    // //print all the subset of the subset of the set of first n natural no
    // //here using the arraylist so still now it was not completed 

    // //if don't do not warry i will back once the arry list is completed

    // public static void PrintSubset(ArrayList<Integer>subset){
    //     for(int i=0;i<subset.size();i++){
    //         System.out.print(subset.get(i));
    //     }
    //     System.out.println();
    // }
    // public static void FindSubset(int n,ArrayList<Integer>subset){
    //     if (n==0) {
    //         PrintSubset(subset);
    //         return;
    //     }
    //     //addd
    //     subset.add(n);
    //     FindSubset(n-1, subset);
    //     //not add
    //     subset.remove(subset.size()-1);
    //     FindSubset(n-1, subset);
    // }
    // public static void main(String[] args) {
    //     int n=3;
    //     ArrayList<Integer> subset=new ArrayList<>();
    //     FindSubset(n, subset);
    // }
    
}
