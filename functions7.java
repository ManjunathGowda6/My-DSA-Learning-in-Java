import java.util.*;
public class functions7 {
    // public static void PrintMyName(String name){// here the fiunction geting creation
    //     System.out.println("name");
    //     return;
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     String name = sc.next();
        
    //     PrintMyName(name);// this is calling the function 


    // add two numbers 
// public static int Sumno(int a, int b){
//     int sum1=a+b;
//     return sum1;
// }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
        
//         // calling the function
//         int sum1=Sumno(a, b);
//         System.out.println(sum1);
        
//     }

       //another way calling and creating the function
       // multiply the two no
    //    public static int Multipy1(int a, int b){
    //     return a*b;
    //    }
    //    public static void main(String[] args) {
    //     Scanner sc= new Scanner(System.in);
    //     int a = sc.nextInt();
    //     int b = sc.nextInt();

    //     //call function
        
    //     System.out.println(Multipy1(a,b));
    //    }

    public static void Factorial1 (int n){
        if (n<0) {
            System.out.println("invalid no");
            return;
        }else if (n==0) {
            System.out.println("1");
            return;
        }
        int fa=1;
        for(int i=n;i>=1;i--){
            fa=fa*i;
        }
        System.out.println(fa);
        return;
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        // call the function
        Factorial1(n);
    }



        
    
}