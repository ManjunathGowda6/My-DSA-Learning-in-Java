import java.util.Scanner;

public class class4 {
    public static void main(String[] args) {
        // my first for loop 

        // for(int a=0;a<15;a=a+1){
        //     System.out.println("hello word");
        // }


        // a=a+1 ========= a++

        //to print the no 1 to 10
        // for(int counter =0;counter <11;counter++){
        //     System.out.println(counter);
        // }

        // if it is from 1  to 10 
        // for(int counter =1;counter <11;counter++){
        //     System.out.println(counter);
        // }
        
        // for the op in the single line like 1 2 3  or 1,2,3
        // for(int counter =1;counter <11;counter++){
        //     System.out.print(counter+" ");
        // }
        // System.out.println();

        // for(int counter =1;counter <11;counter++){
        //     System.out.print(counter+",");
        // }


        // for for loop genarlly using the variable is i
        // for(int i =0;i<11;i++){
        //     System.out.print(i+" ");
        // }

        // to print even no till 100
        // for(int i = 0;i<101;i=i+2){
        //     System.out.print(i+" ");
        // }

        // print the no didvisble by 4 till 452]
        // for(int i = 0;i<453;i++){
        //     if (i%4==0) {
        //         System.out.print(i+" ");    
        //     }
        // }

        
        
        
        
        
        
        // while loop 
        //in while loop the inilaize and the updatation is outside the loop condition
        // int i =0;
        // while (i<11) {
        //     System.out.print(i+" ");
        //     i=i+1; // i++;
        // }


        //to print hello world 20 times 
        // int i =0;
        // while (i<20) {
        //     System.out.println("hello  word");
        //     i++;//i=i+1;
        // }


        // to print the no only devisible by 3 
        // int i = 0;
        // while (i<350) {
        //     if (i%3==0) {
        //         System.out.print(i+" "); 
        //     }
        // i++;
        // }

        
        
        
        
        
        
        
        
        
        
        
        
        //now i am going with the do while loop to start
        // int i = 0;
        // do{
        //     System.out.print(i+" ");
        //     i++;
        // }while(i<0);

        // here the do while will print the atleast 1 time
        // int i = 0;
        // do{
        //     System.out.print(i+" ");
        //     i++;
        // }while(i<0);

        // to prinnt the no is divisible by 6
        // int i = 0;
        // do{
        //     if (i%6==0) {
        //         System.out.print(i+" ");   
        //     }
        // i++;
        // }while(i<600);


        // now print the first sum of n natural no?
        // Scanner sc = new  Scanner(System.in);
        // int n = sc.nextInt();
        // int sum =0;
        // for(int i = 0;i<=n;i++){
        //     sum=sum+i;
        // }
        // System.out.println(sum);

        // do the same in the while loop:
        // Scanner sc = new  Scanner(System.in);
        // int n = sc.nextInt();
        // int sum =0;
        // int i = 0;
        // while (i<=n) {
        //     sum=sum+i;
        //     i++;
        // }
        // System.out.println(sum);


        // now in the do while loop 
        // Scanner sc = new  Scanner(System.in);
        // int n = sc.nextInt();
        // int sum =0;
        // int i =0;
        // do{
        //     sum=sum+i;
        //     i++;
        // }while(i<=n);
        // System.out.println(sum);


        //print the table of the user no?

        // Scanner sc = new  Scanner(System.in);
        // System.out.print("enter the no that you want the table:");
        // int n = sc.nextInt();
        // for(int i = 1;i<11;i++){
        //     System.out.println(n+"x"+i+"="+n*i);
        // }

        // in the while loop 
        // Scanner sc = new  Scanner(System.in);
        // int n = sc.nextInt();
        // int i = 1;
        // while (i<11) {
        //     System.out.println(n+"x"+i+"="+n*i);
        //     i++;    
        // }


        // now in the do while loop
        // Scanner sc = new  Scanner(System.in);
        // int n = sc.nextInt();
        // int i=1;
        // do{
        //     System.out.println(n+"x"+i+"="+n*i);
        //     i++;
        // }while(i<11);


        //  print all the ven no till n?
        // Scanner sc= new Scanner(System.in);
        // int n=sc.nextInt();
        // for(int i =0;i<=n;i++){
        //     if (i%2==0) {
        //         System.out.print(i+" ");   
        //     }
        // }

        //try 
        // for(; ;){
        //     System.out.println("Manjunath D");
        // }


        //
        Scanner sc=new Scanner(System.in);
        int a;
        do{
            System.out.println("enter the 1 or 0:");
            a=sc.nextInt();
            if (a==1) {
                System.out.println("enter the marks:");
                int marks=sc.nextInt();
                if (marks>=90 && marks<=100) {
                    System.out.println("this is good");
                } else if (marks>=60 && marks<=89) {
                    System.out.println("this is also good");
                } else if (marks>=0 && marks<=59) {
                    System.out.println("this is good as well");
                } else {
                    System.out.println("invalid marks");
                }
            }
            else if (a==0) {
                System.out.println("then stop:");
            }else{
                System.out.println("invalid input type 0 or 1");
            }
        }while(a!=0);
        System.out.println("hello");


        // calculator
        /* Scanner sc =  new Scanner(System.in);
        System.out.println("eneter the first no:");
        int a = sc.nextInt();
        System.out.println("enter the secound no:");
        int b = sc.nextInt();
        System.out.println("eneter 1 to add");
        System.out.println("enter 2 to -");
        System.out.println("enter 3 to *");
        System.out.println("enter 4 to /");
        System.out.println("enter 5 too %");

        int c = sc.nextInt();

        switch(c){
            case 1 :System.out.println("the result is"+a+b);
            break;
            case 2 :System.out.println("the result is"+(a-b));
            break;
            case 3 :System.out.println("the result is"+a*b);
            break;
            case 4 :
            if (b==0) {
                System.out.println("the o can not be diviser");    
            } else {
                System.out.println("the result is:"+a/b);
            }
            case 5 :
            if (b==0) {
                System.out.println("the denominator can't be 0");
            }else {
                System.out.println("the result is"+a%b);
            }
            default : System.out.println("inaviid intput");

        } */


    }
    
}
