import java.util.Scanner;

public class class13sbuilder {
    public static void main(String[] args) {

        //synax
        // StringBuilder sb=new StringBuilder("manjunath");
        // System.out.println(sb);\

        // for input for the user 
        // Scanner sc=new Scanner(System.in);
        // String s=sc.next();
        // StringBuilder fa=new StringBuilder(s);
        // System.out.println(s);


        //another way of the giving i/p
        // Scanner sc=new Scanner(System.in);
        // StringBuilder sb=new StringBuilder(sc.next());
        // System.out.println(sb);


        // //for index using charAt
        // System.out.println(sb.charAt(0));// also can write only sb.chatAt(0)

        // //for alternation use set chat at 
        // sb.setCharAt(0,'p');
        // System.out.println(sb);

        // //to insert the extra 
        // sb.insert(9,'a');
        // System.out.println(sb);

        // //delete the any wrong or extra entry
        // sb.delete(9, 10);
        // System.out.println(sb);

        // //append it usess to add the char at end
        // sb.append('d');
        // sb.append('1');
        // System.out.println(sb);

        // //to print the length of the string
        // System.out.println(sb.length());

        //to print the reversal of the string like "hii" to "iih"

        StringBuilder sb1=new StringBuilder("helloo");
        for(int i=0;i<sb1.length()/2;i++){
            int front=i;
            int back=sb1.length()-1-i;//like 5-1-0

            char frontchar = sb1.charAt(front);
            char backchar= sb1.charAt(back);

            sb1.setCharAt(front, backchar); 
            sb1.setCharAt(back, frontchar);
        }
        System.out.println(sb1);


    }
    
}
