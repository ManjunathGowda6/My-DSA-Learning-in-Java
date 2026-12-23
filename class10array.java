import java.util.*;

public class class10array {

    //the question is :
    //Take an array of names as input from the user and print them on the screen
    // public static void main(String[] args) {
    //     Scanner sc =new Scanner(System.in);
    //     int size=sc.nextInt();
    //     String[] Names=new String[size];

    //     for(int i =0;i<size;i++){
    //         Names[i]=sc.next();
    //     }

    //     for(int i=0;i<Names.length;i++){
    //         System.out.println("name " + (i+1) +" is : " + Names[i]);//see here i =0 when you add the 1 i+1=1 so like it will print
    //         //name 1 is : 1
    //         //name 2 is : 5
    //         //name 3 is : 9
    //     }   
    // }


    //Find the maximum & minimum number in an array of integers

    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int size=sc.nextInt();
        // int[] maxmin1=new int[size];

        // for(int i= 0;i<size;i++){
        //     maxmin1[i]=sc.nextInt();
        // }

        // int min=Integer.MAX_VALUE;
        // int max=Integer.MIN_VALUE;

        // for(int i=0;i<maxmin1.length;i++){
        //     if (maxmin1[i]>=max) {
        //         max=maxmin1[i];
        //     }
        //     if (maxmin1[i]<=min) {
        //         min=maxmin1[i];                
        //     }
        // }
        // System.out.println("smaller no:"+min);
        // System.out.println("larger no:"+max);


        //Take an array of numbers as input and check if it is an array sorted in ascending order?
        Scanner sc = new Scanner(System.in);
        int size=sc.nextInt();
        int[] maxmin1=new int[size];

        for(int i= 0;i<size;i++){
            maxmin1[i]=sc.nextInt();
        }
        boolean asc=true;
        for(int i=0;i<maxmin1.length-1;i++){/*here why -1 becouse the array will check the extra no like the size is 3
             then th eindexing was 0,1,2 so the 3 is not thre so -1 help to 2
             it will end withe end of the array*/
            if (maxmin1[i]>maxmin1[i+1]) {
                asc=false;          
            }
        }
        if (asc==true) {
            System.out.println("the array is in asending order");
        }else{
            System.out.println("it was not in the asending order");
        }
    }
}
