public class class23quicksort {
    public static int Partition(int arr[],int low, int high){
        int pivot=arr[high];
        int i= low-1;

        for(int j=low;j<high;j++){//here why < becouse high is alredy a pivot then lessthan high is the corrct
            if (arr[j]<pivot) {
                i++;
                //swap
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        //for to swap the pivot with the right space or right index
        i++;
        int temp=arr[i];
        arr[i]=arr[high];//here before thre is arr[i]=pivot;//this also work
        arr[high]=temp;
        return i;//here i is the index of the pivot

    }

    public static void Quicksort(int arr[],int low,int high){
        if (low<high) {
            int pivot=Partition(arr,low,high);

            Quicksort(arr, low, pivot-1);
            Quicksort(arr, pivot+1, high);
        }
    }
    public static void main(String[] args) {
        int arr[]={6,3,9,5,2,8};

        Quicksort(arr, 0, arr.length-1);

        //for to print the array
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

    }
}
