import java.util.Scanner;

public class class12strings {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        // System.out.println("enter your name:");
        // String name= sc.nextLine();
        // System.out.println("your name is:"+name);


        //compare 
        // Scanner sc= new Scanner(System.in);
        // String name1 = "hij";
        // String name2="hih";

        //s1>s2=+ve bvalue any no like 7,5,6 like that
        //s1==s2=0
        //s1<s2=-ve value

        // if (name1.compareTo(name2)>0) {
        //     System.out.println("string are equal");            
        // }else{
        //     System.out.println("strings are not equal");
        // }



        //substring
        String sen="i am manjunath i am learning the java with DSA";
        String name=sen.substring(5);
        System.out.println(name);


        //adding in the string 
        String str="hi";
        str=str+'i';//in the nest class use append becouse time and the space complexity is very less
        System.out.println(str);
    }
}
