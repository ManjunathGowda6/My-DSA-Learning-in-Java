import java.util.*;
public class class11array2d {
    public static void main(String[] args) {
        // Scanner sc=new Scanner(System.in);
        // int rows=sc.nextInt();
        // int clms=sc.nextInt();

        // int[][] twodarray=new int[rows][clms];

        // for(int i=-0;i<rows;i++){
        //     for(int j=0;j<clms;j++){
        //         twodarray[i][j]=sc.nextInt();
        //     }
        // }

        // //o/p
        // for(int i=0;i<rows;i++){
        //     for(int j=0;j<clms;j++){
        //         System.out.print(twodarray[i][j]+" ");  // no println becouse it will go go new line
        //     }
        //     System.out.println();
        // }


        //take a matrix as a i/p from user and search for a given no x

        // Scanner sc=new Scanner(System.in);
        // int rows=sc.nextInt();
        // int clms=sc.nextInt();

        // int[][] twodarray=new int[rows][clms];

        // for(int i=-0;i<rows;i++){
        //     for(int j=0;j<clms;j++){
        //         twodarray[i][j]=sc.nextInt();
        //     }
        // }
        // int x=sc.nextInt();
        // for(int i=0;i<rows;i++){
        //     for(int j=0;j<clms;j++){
        //         if (twodarray[i][j]==x) {
        //             System.out.println(i+","+j);
        //         }
        //     }
        // }


        // make the print matrix reversal
        Scanner sc= new Scanner(System.in);
        int rows=sc.nextInt();
        int clms=sc.nextInt();

        int[][] twodarray=new int[rows][clms];

        for(int i=0;i<rows;i++){
            for(int j=0;j<clms;j++){
                twodarray[i][j]=sc.nextInt();
            }
        }

        for(int j=0;j<clms;j++){
            for(int i=0;i<rows;i++){
                System.out.print(twodarray[i][j]+" ");// no print ln becouse it goes to new line 
            }
            System.out.println();
        }


    }
    
}
