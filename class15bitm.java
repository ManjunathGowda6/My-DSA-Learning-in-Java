import java.util.Scanner;

public class class15bitm {
    public static void main(String[] args) {

        // get operation in bit for batter understanding see the notes
        //makes the get to like read operation
        // int n=5;
        // int pos =1;
        // int bitmask=1<<pos;
        // if ((bitmask & n) == 0) {
        //     System.out.println("the bit is zero");
        // }else {
        //     System.out.println("the bit is one");
        // }


        // for set now
        //it makes the no to become the 1

        // int n=5;//0101
        // int pos =1;
        // int bitmask=1<<pos;//0001<<1
        // int ans = bitmask | n;//0010 OR 0101
        // System.out.println(ans);//0111


        //clear
        //this make the particular bit into 0
        // and also first NOT after AND
        // int n=5;
        // int pos =2;
        // int bitmask=1<<pos;
        // int not1=~bitmask;//here NOT operation // and also this int not1=~(bitmask);
        // int ans=not1 & n;//here AND operation
        // System.out.println(ans);


        //update combine of the set and the clear 

        Scanner sc=new Scanner(System.in);
        int oper=sc.nextInt();
        if (oper==1) {
            //set like OR operation 
            int n=5;//0101
            int pos =1;
            int bitmask=1<<pos;//0001<<1
            int ans = bitmask | n;//0010 OR 0101
            System.out.println(ans);//0111           
        }else if (oper==0) {
            int n=5;
            int pos =2;
            int bitmask=1<<pos;
            int not1=~bitmask;//here NOT operation // and also this int not1=~(bitmask);
            int ans=not1 & n;//here AND operation
            System.out.println(ans);
        }else{
            System.out.println("invaild input");
        }



        

        
    }
    
}
