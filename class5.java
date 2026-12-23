import java.util.Scanner;

public class class5 {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // int m=sc.nextInt();
        // // for
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<m;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        // another pattern
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // int m=sc.nextInt();
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=m;j++){
        //         if (i==1 || i==n || j==1 || j==m){
        //             System.out.print("*");
        //         } else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }


        // anothet off peramit
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // int m=sc.nextInt();
        // for(int i =1;i<=n;i++){
        //     for(int j=1;j<=m;j++){
        //         if (i==j || i>j) {
        //             System.out.print("*");
        //         } else {
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }


        //another
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // for(int i = 1;i<=n;i++){
        //     for(int j = 1;j<=n;j++){
        //         if (i+j==n+1 || i+j<n+1) {
        //             System.out.print("*");
        //         }else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }
        


        //another
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
        //         if (i+j>n+1 || i+j==n+1) {
        //             System.out.print("*");   
        //         }else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }

        //another
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
        //         if (i==j || i>j) {
        //             System.out.print(j+" ");  
        //         }else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }

        //another
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
        //         if (i+j<n+1 || i+j==n+1) {
        //             System.out.print(j+" ");
        //         }else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }

        // anoether 
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // int a =1;
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
        //         if (i==j || i>j) {
        //             System.out.print(a+" ");
        //             a++;// this is means number= number + 1 
        //         }else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }


        // another 
        // Scanner sc=new Scanner(System.in);
        // int n=sc.nextInt();
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
        //         int k=i+j;
        //         if ((i==j || i>j)&& k%2==0) {
        //             System.out.print("1");
        //         }else if ((i==j || i>j) && k%2==1) {
        //             System.out.print("0");   
        //         }else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println();
        // }








        // now home work start 
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n*2-1;j++){
                if (i+j>n && i+j<=2*n){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

            



    }  
    
}
