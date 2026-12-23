import java.util.ArrayList;
import java.util.Collections;//or you can also use the java.util.*;//but drawback is unnessary imports
public class class25Arraylist {
    public static void main(String[] args) {
        //for like syntx
        ArrayList<Integer> List1=new ArrayList<>();//or also ArrayList<Integer> List1=new ArrayList<Integer>();
        // ArrayList<Boolean> List2=new ArrayList<>();
        // ArrayList<String> List3=new ArrayList<>();
        
        // for add the elements 
        List1.add(6);
        List1.add(0);
        List1.add(8);
        List1.add(2);
        List1.add(3);
        List1.add(1);

        System.out.println(List1);// for print
        
        //get the element
        int get=List1.get(0);
        System.out.println(get);//System.out.println(List1.get(0));


        //to add the element in between
        List1.add(1,1);
        System.out.println(List1);

        //to set a new elemnt like replace or like update 
        List1.set(0, 5);
        System.out.println(List1);


        //delete element
        List1.remove(0);
        System.out.println(List1);

        //for the size of the list 
        int size=List1.size();
        System.out.println(size);//System.out.println(List1.size());

        //get index of
        // List1.indexOf(2);
        System.out.println(List1.indexOf(2));

        //to check it empty or not
        System.out.println(List1.isEmpty());//it will say true or false 

        //to delete all use this 
        // List1.clear();
        // System.out.println(List1);

        //to check it cantins or not
        System.out.println(List1.contains(3));

        //loops 
        for(int i=0;i<List1.size();i++){
            System.out.print(List1.get(i)+" ");
        }

        //sorting can done 
        Collections.sort(List1);
        System.out.println("\n"+List1);

    }
    
}
