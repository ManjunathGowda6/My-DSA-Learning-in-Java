import java.util.Scanner;

public class class9 {

    public static void main(String[] args) {
        // int[] marks=new int[3];
        // marks[0]=95;
        // marks[1]=98;
        // marks[2]=89;
        // for(int i=0;i<3;i++){
        //     System.out.println(marks[i]);
        // }


        //another way of arry initalation
        // int[] marks={98,95,89};
        // for(int i=0;i<3;i++){
        //     System.out.println(marks[i]);
        // }


        //another way taking the inpit from the uuser
        // Scanner sc = new Scanner(System.in);
        // int size=sc.nextInt();
        // int[] numbers=new int[size];
        // for(int i= 0;i<size;i++){
        //     System.out.println(numbers[i]);
        // }


        // now taking i/p from the user  of all index values
        // Scanner sc=new Scanner(System.in);
        // int size = sc.nextInt();
        // int[] firstarray=new int[size];

        // //for loop for i/p
        // for(int i=0;i<size;i++){
        //     firstarray[i]=sc.nextInt();
        // }
        // for(int i=0;i<size;i++){
        //     System.out.println(firstarray[i]);
        // }


        //array with search the index and leanear search\
        Scanner sc= new Scanner(System.in);
        int size = sc.nextInt();
        int[] firstarray1 = new int[size];

        for(int i = 0;i<size;i++){
            firstarray1[i]=sc.nextInt();
        }
        //now ging to the user to enter the search no
        System.out.println("enter the no that you want the index:");
        int x = sc.nextInt();

        for(int i = 0;i<firstarray1.length;i++){
            if (firstarray1[i]==x) {
                System.out.println(i);//i want to type only the index value not full like firstarry1[i] only use i for the index only
            }
        }

    }
}