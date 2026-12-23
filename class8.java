import java.util.Scanner;

public class class8 {
    // public static void PrintAvarage(int a,int b,int c){
    //     double av=(a+b+c)/3;
    //     System.out.println(av);
    //     return;
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int a = sc.nextInt();
    //     int b = sc.nextInt();
    //     int c = sc.nextInt();
    //     // call the function
    //     PrintAvarage(a, b, c);
    // }
    


    // print sum of all odd no
    // public static void Oddno(int n){
    //     int sum1=0;
    //     for(int i = 1;i<=n;i=i+2){
    //         sum1=sum1+i;
    //     }
    //     System.out.println(sum1);
    //     return;
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     //
    //     Oddno(n);
    // }

    // to the grater in the two no
    // public static void Grater1(int a, int b){
    //     if (a>b) {
    //         System.out.println("this is grater no:"+a);
    //         return;
    //     }else if (b>a) {
    //         System.out.println("the is grater no"+b);
    //         return;
    //     }else{
    //         System.out.println("here both are equal");
    //         return;
    //     }
    // }
    // public static void main(String[] args) {
    //      Scanner sc = new Scanner(System.in);
    //      int a  =  sc.nextInt();
    //      int b = sc.nextInt();
    //      //
    //     Grater1(a, b);
    // }




    // the takes radius and gives the circumfarance 
    // public static void Ciecle1(double r){
    //     System.out.println(2*3.14*r);
    //     return;
    // }
    // public static void main(String[] args) {
    //     Scanner sc =  new Scanner(System.in);
    //     int r = sc.nextInt();
    //     //
    //     Ciecle1(r);
    // }


    // vote eligible condiction >18
    // public static void Vote1(int age){
    //     if (age>18) {
    //         System.out.println("the person is eligible for the vote");
    //         return;
    //     }else if (age<0) {
    //         System.out.println("inavaid age no");
    //         return;
    //     }else{
    //         System.out.println("the person is not eligible for the age");
    //         return;
    //     }
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int age = sc.nextInt();
        
    //     Vote1(age);
    // }


    // write the infinate loop
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int n = sc.nextInt();
    //     int i=1;
    //     int j=0;
    //     do{
    //         System.out.println("infinate");
    //     i++;
    //     }while(i!=j);
    // }    



    // the corrct form of do while loop is
    // the pervois one was will stop after long time but this wil not stop
    // public static void main(String[] args) {
    //     do{
    //         System.out.println("infinate");
    //     }while(true); 
    // }

    // int for user to ho manyb till user wants and count the +Ve and -ve and 0's
    // public static void main(String[] args) {
    //     Scanner sc =new Scanner(System.in);
    //     System.out.print("enter the count of how much you have to enter:");
    //     int n =sc.nextInt();
    //     int countpos=0;
    //     int countnev=0;
    //     int countzero=0;
    //     for(int i=1;i<=n;i++){
    //         int a =sc.nextInt();
    //         if (a>0) {
    //             countpos=countpos+1;
    //         }else if (a<0) {
    //             countnev=countnev+1;
    //         }else{
    //             countzero=countzero+1;
    //         }
    //     }
    //     System.out.println("the total no of +ve:"+countpos);
    //     System.out.println("the total no of -ve:"+countnev);
    //     System.out.println("the total no of zero:"+countzero);
    // }



    // the power of the no like 2 to the power of 3 using X and N in fuction
    // public static long Power1(long x, long n){
    //     long ans=1;
    //     for(int i=1;i<=n;i++){// can also write for(int i= 1;i<n;i++)  why i taken 2 becouse like 2*2 is the secound 2 is coing for the secound time
    //         ans=ans*x;
    //     }
    //     return ans;
    // }
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("enter the no:");
    //     long x=sc.nextInt();
    //     System.out.println("enter the power of that no:");
    //     long n=sc.nextInt();
    //     //call the fuction
    //     System.out.println(Power1(x, n));
        
    // }



    // again trying 
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("enter the no:");
    //     int x=sc.nextInt();
    //     System.out.println("enter the power of that no:");
    //     int n=sc.nextInt();
    //     int ans = x;
    //     for(int i =2;i<=n;i++){
    //         ans = ans*x;
    //     }
    //     System.out.println(ans);
    // }

    // question mixed one and another


    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("enter the no:");
    //     int x=sc.nextInt();
    //     System.out.println("enter the power of that no:");
    //     int n=sc.nextInt();
    //     int ans=x;

    //     // can also write for(int i= 1;i<n;i++)  why i taken 2 becouse like 2*2 is the secound 2 is coing for the secound time
    //     for(int i=1;i<=n;i++){          
    //         ans=ans*x;
    //     }
    //     System.out.println(ans);
    // }


    // program to find the greatest common diviser HCF in maths
    // public static int GCD(int a, int b){
    //     int temp1=1;
    //     int n;
    //     if (a>b) {
    //         n=a;
    //     }else if (a==b) {
    //         n=a;
    //     }else{
    //         n=b;
    //     }

    //     for(int i=1;i<=n;i++){
    //         if (a%i==0) {
    //             if (b%i==0) {
    //                 temp1=i;
    //             } 
    //         }
    //     }
    //     return temp1;
    // } 
    // public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);
    //     System.out.println("enter the first no:");
    //     int a=sc.nextInt();
    //     System.out.println("Enter the secound no:");
    //     int b=sc.nextInt();
    //     // calling fuction
    //     System.out.println(GCD(a,b));

    // }

    

    // fibonacci series means 011235 meand 0+1=1 and 1+1=2,1+2=3,2+3=5  so  on

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=0;
        int b=1;
        int temp;
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            temp=b;
            b=a+b;
            a=temp;
        }
    }

}
