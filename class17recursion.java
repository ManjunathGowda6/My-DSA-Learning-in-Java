import java.util.Scanner;

public class class17recursion {


    // 1.print the no from 5 to 1
    // public static void main(String[] args) {
    //     // print the no from 5 to 1
    //     //in iteration 
    //     for(int i=5;i>0;i--){
    //         System.out.println(i);
    //     }
    // }



    //in recursion the same problem 
    // public static void PrintNumber(int n){
    //     if (n==0) {
    //         return;//this if is the n=base case(main condition) as i written in my notes            
    //     }
    //     System.out.println(n);//here printing
    //     PrintNumber(n-1);//here writing the condiation
    // }

    // public static void main(String[] args) {
    //     int n=5;
    //     PrintNumber(n);//caling function
    // }




    //2.print the no from 1 to 5
    // public static void PrintNo(int n){
    //     if (n==6) {
    //         return;
    //     }
    //     System.out.println(n);
    //     PrintNo(n+1);
    // }
    // public static void main(String[] args) {
    //     int n=1;
    //     PrintNo(n);
    // }



    //3.print sum of n natural no
    //in iteration
    // public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);
    //     int sum=0;
    //     int n=sc.nextInt();
    //     for(int i=1;i<=n;i++){
    //         sum = sum+i;
    //     }
    //     System.out.println(sum);
    // }


    //3.print sum of n natural no
    //in recurtion
    // public static void Sum2(int i,int n,int sum){
    //     if (i==n) {
    //         sum+=i;
    //         System.out.println(sum);
    //         return;
    //     }
    //     sum+=i;//sum=sum+i;
    //     Sum2(i+1, n, sum);
    // }
    // public static void main(String[] args) {
    //     //calling a function another way
    //     Sum2(1, 5, 0);
    // }


    //what if i add another print inside the aove program
    // public static void Sum2(int i,int n,int sum){
    //     if (i==n) {
    //         sum+=i;
    //         System.out.println(sum);
    //         return;
    //     }
    //     sum+=i;//sum=sum+i;
    //     Sum2(i+1, n, sum);
    //     System.out.println(i);//this is the line added 
    //     //in stack it will print like this this how works the recursion 
    //     //have any doubt watch the youtube video 17 class java DSA apna college 36:52 sec pause 
    // }
    // public static void main(String[] args) {
    //     //calling a function another way
    //     Sum2(1, 5, 0);
    // }


    // //4.print the factorial of no n
    // //in iteration
    // public static void main(String[] args) {
    //     int fa = 1;
    //     Scanner sc= new Scanner(System.in);
    //     int n =sc.nextInt();
    //     for(int i=n;i>0;i--){
    //         fa=fa*i;
    //     }
    //     System.out.println(fa);
    // }



    // //4.print the factorial of no n
    // //in recursion
    // public static void Fa(int i, int faa){//here the i it's self n
    //     if (i==1) {
    //         faa=faa*i;//base case
    //         System.out.println(faa);
    //         return;
    //     }
    //     faa=faa*i;
    //     Fa(i-1, faa);
    // }
    // public static void main(String[] args) {
    //     Fa(5, 1);//calling a function
    // }


    // //5.print the fibonaci series till nth term
    // //in iteration
    // public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);
    //     int n=sc.nextInt();
    //     int a=0;
    //     int b=1;
    //     for(int i=1;i<=n;i++){
    //         System.out.print(a+" ");
    //         //swap like 
    //         int temp=b;
    //         b=a+b;
    //         a=temp;
    //     }  
    // }



    //5.print the fibonaci series till nth term
    //in recursion
    // public static void Fib(int a,int b,int n){
    //     if (n==0) {
    //         return;//base case           
    //     }
    //     int c=a+b;
    //     System.out.print(" "+c);
    //     Fib(b, c, n-1);//here replacing a,b with b,c 
    // }
    // public static void main(String[] args) {
    //     int a=0, b=1;
    //     System.out.print(a+" "+b);
    //     int n=7;
        
    //     Fib(0,1, n-2);//here y n-2 becouse 0 and 1 are alredy printed
    // }



    // //to print the xpower n 
    // //here n is the stack value count
    // public static int XpowMain(int x,int n){
    //     if (n==0) {//BASE CASE 1
    //         return 1;
    //     }
    //     if (x==0) {//BASECASE 2
    //         return 0;
    //     }

    //     int Xpow1 = XpowMain(x,n-1);
    //     int Xpow = x*Xpow1;//acutal logic or work in notes logic returned
    //     return Xpow;
    // }
    // public static void main(String[] args) {
    //     //call the function 
    //     int ans=XpowMain(2, 3);
    //     System.out.println(ans);
    // }





    //to print the xpower log n
    //here n is the stack value count
    public static int XpowMain(int x,int n){
        if (n==0) {//BASE CASE 1
            return 1;
        }
        if (x==0) {//BASECASE 2
            return 0;
        }
        //n is even 
        if (n%2==0) {
            return XpowMain(x, n/2)*XpowMain(x, n/2);
        }else{//n is odd 
            return XpowMain(x, n/2)*XpowMain(x, n/2)*x;
        }
    }
    public static void main(String[] args) {
        //call the function 
        int x=2,n=5;
        int ans=XpowMain(x, n);
        System.out.println(ans);
    }

    









    
}
