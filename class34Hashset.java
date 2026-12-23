import java.util.*;
public class class34Hashset {

    public static void main(String[] args) {
        //create 
        HashSet<Integer> set=new HashSet<>();//same as arraylist 


        //insert
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);// it will not added becouse there is no duplicate value 

        // //serach 
        // //use spacial word that is contains 
        // if (set.contains(1)) {
        //     System.out.println("set contaions 1");
        // }
        // if (!set.contains(6)) {
        //     System.out.println("set not cantion 6");
        // }

        // //delete the element 
        // set.remove(1);
        // if (!set.contains(1)) {
        //     System.out.println("set not contaions 1");
        // }

        //size 
        System.out.println("the size of the set is:"+set.size());//only unique no duplicate 

        //to print all elements 
        System.out.println(set);

        //to use the like for(int i=0;i<n;i++) like that here use itarator 
        Iterator it=set.iterator();//here like import is imp
        //here two function 
        //1.hashnext function ,2.next function

        while (it.hasNext()) {
            System.out.print(it.next()+" "); 
        }

        
    }
}