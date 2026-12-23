import java.util.*;

public class class16sorting {
    // public static void Sorting (int[] arr){
    //     //time complexity is O(n^2)
    //     //
    //     for(int i=0;i<arr.length;i++){
    //         for(int j=0;j<arr.length-i-1;j++){
    //             if (arr[j]>arr[j+1]) {
    //                 //swap
    //                 int temp=arr[j];
    //                 arr[j]=arr[j+1];
    //                 arr[j+1]=temp;
    //             }
    //         }
    //     }
    //     for(int i=0;i<arr.length;i++){
    //         System.out.print(arr[i]+" ");
    //     }
    //     return;
    // }
    // public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);
    //     int size = sc.nextInt();
    //     int[] arr=new int[size];

    //     for(int i=0;i<arr.length;i++){
    //         arr[i]=sc.nextInt();
    //     }
    //     //calling function
    //     Sorting(arr);
    // }



    //selection sort
    // public static void Sorting (int[] arr){
    //     //time complexity is O(n^2)
    //     //
    //     for(int i=0;i<arr.length-1;i++){
    //         int smallest=i;
    //         for(int j=i+1;j<arr.length;j++){
    //             if (arr[smallest]>arr[j]) {
    //                 smallest=j;
    //             }
    //         }
    //         //swap
    //         int temp=arr[smallest];
    //         arr[smallest]=arr[i];
    //         arr[i]=temp;
    //     }
    //     for(int i=0;i<arr.length;i++){
    //         System.out.print(arr[i]+" ");
    //     }
    //     return;
    // }
    // public static void main(String[] args) {
    //     Scanner sc=new Scanner(System.in);
    //     int size = sc.nextInt();
    //     int[] arr=new int[size];

    //     for(int i=0;i<arr.length;i++){
    //         arr[i]=sc.nextInt();
    //     }
    //     //calling function
    //     Sorting(arr);
    // }


    //insertion sort
    public static void Sorting (int[] arr){
        //time complexity is O(n^2)
        //
        for(int i=1;i<arr.length;i++){
            int current=arr[i];
            int j=i-1;
            while (j>=0 && current<arr[j]) {
                arr[j+1]=arr[j];
                j--;
            }
            //placement means it opsite happen no swap no like that
            arr[j+1]=current;      
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr=new int[size];

        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        //calling function
        Sorting(arr);
    }

     





    
}
