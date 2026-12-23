import java.util.*;
public class class3 {
    public static void main(String[] args) {
        /*System.out.print("enter your age:");
        Scanner i= new Scanner(System.in);
        int a = i.nextInt();
        if (a<18) {
            System.out.println("adult");
        } else{
            System.out.println("not adult");
        }
            */



        // checking the no  is even or odd
        /*
        Scanner i= new Scanner(System.in);
        System.out.println("enter the no:");
        int a = i.nextInt();
        if (a%2==0) {
            System.out.println("the no is even");
        } else {
            System.out.println("the no is odd");
        }
        */



        //now goiung to the else i:
        /* Scanner i= new Scanner(System.in);
        System.out.print("enter the no a:");
        int a = i.nextInt();
        System.out.print("enter  the no b:");
        int b =i.nextInt();

        if (a==b) {
            System.out.println("they are equal");
        }else if (a>b) {
            System.out.println("a is grater  than b");
        }
        else{
            System.out.println("b is grather than a");
        } */


        // mow switch and the break
        // it is to overcome the draw back of the if else length

        Scanner i = new Scanner(System.in);
        int button= i.nextInt();

        switch(button) {
            case 1 : System.out.println("hello");
            break;
            case 2 : System.out.println("namaste");
            break;
            case 3 : System.out.println("i am going good");
            break;
            case 4 : System.out.println("i am learnt now");
            break;
            case 5 :System.out.println("ok i am geeting an error");
            break;
            default : System.out.println("the end of the code to the third class");
        }        

    }
}