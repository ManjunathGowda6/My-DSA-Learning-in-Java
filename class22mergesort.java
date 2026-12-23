import java.util.*;
public class class22mergesort {
    //time complexity is O(n)+logn=O(nlogn)
    public static void Mergeconquer(int arr[],int si,int mid,int ei){
        int merger[]=new int[ei-si+1];

        int i1=si;//staring array
        int i2=mid+1;//secund array
        int x=0;//for merger
        
        while (i1<=mid && i2<=ei) {
            if (arr[i1]<=arr[i2]) {
                merger[x++]=arr[i1++];//increment and the adding with the new array in the same line
            }else{
                merger[x++]=arr[i2++];
            }
        }

        while (i1<=mid) {
            merger[x++]=arr[i1++];
        }

        while (i2<=ei) {
            merger[x++]=arr[i2++];
        }

        //now copy the merged array with merged array
        for(int i=0,j=si;i<merger.length;i++,j++){
            arr[j]=merger[i];
        }
    }

    public static void Mergedivide(int arr[],int si,int ei){
        if (si>=ei) {//then it is having an single element as balance
            return;
        }

        int mid= si+(ei-si)/2;  //(si+ei)/2; why not this mean due to some space complexity problem in the larage no
        Mergedivide(arr,si,mid);
        Mergedivide(arr, mid+1, ei);
        Mergeconquer(arr,si,mid,ei);//this function i will create
    }
    
    public static void main(String[] args) {
        int arr[]={6,3,8,5,2,7};
        //int n=arr.length;

        Mergedivide(arr, 0, arr.length-1);//here the n-1 is becouse the staring with index 0
        
        //now print the array
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        //total time complexity is O(nlogn)
    }
}
