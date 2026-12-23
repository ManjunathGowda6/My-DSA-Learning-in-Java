import java.util.*;

public class class3homework {
    public static void main(String[] args) {
        //  basic calculator
        // Scanner i = new Scanner(System.in);
        // System.out.println("enter the first no:");
        // int a = i.nextInt();
        // System.out.println("enter the secound no:");
        // int b = i.nextInt();
        // System.out.println("i is addtion");
        // System.out.println("2 is for the subtraction");
        // System.out.println("3 is the multiplication");
        // System.out.println("4 is division");
        // System.out.println("5 is modules");
        // int c = i.nextInt();

        // switch(c){
        //     case 1 :System.out.println("result ="+(a+b));
        //     break;
        //     case 2 :System.out.println("result is ="+(a-b));
        //     break;
        //     case 3 :System.out.println("result is ="+(a*b));
        //     break;
        //     case 4 :if (b==0) {
        //         System.out.println("0 can not use for diviser");
        //     } else {
        //         System.out.println("result is ="+(a/b));
        //     }
        //     break;
        //     case 5 :if (b==0) {
        //         System.out.println("0 can be use as the diviser");
        //     } else {
        //         System.out.println("result is ="+(a%b));
        //     }
        //     break;
        //     default : System.out.println("invalid input");
        // }


        // Ask the user to enter the number of the month & print the name of the month
        Scanner i = new Scanner(System.in);
        int a = i.nextInt();

        switch(a){
            case 1 : System.out.println("jan");
            break;
            case 2 : System.out.println("feb");
            break;
            case 3 : System.out.println("march");
            break;
            case 4 : System.out.println("april");
            break;
            case 5 : System.out.println("may");
            break;
            case 6 : System.out.println("june");
            break;
            case 7 : System.out.println("july");
            break;
            case 8 : System.out.println("august");
            break;
            case 9 : System.out.println("septem");
            break;
            case 10 : System.out.println("oct");
            break;
            case 11: System.out.println("nov");
            break;
            case 12 : System.out.println("dec");
            break;
            default : System.out.println("invalif month no");

        }

    }
    
}
