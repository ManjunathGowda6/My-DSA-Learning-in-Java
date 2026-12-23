public class class18recursion2 {

    // // 1.towerof hanoi problem 
    // public static void TowerOfHonai(int n,String src,String hlp,String dest){
    //     if (n==1) {
    //         System.out.println("tranfor from"+n+" from "+src+" to "+dest);
    //         return;
    //     }

    //     TowerOfHonai(n-1, src, dest, hlp);
    //     System.out.println("tranfor from"+n+" from "+src+" to "+dest);
    //     TowerOfHonai(n-1, hlp, src, dest);
    // }
    // public static void main(String[] args) {
    //     int n=3;
    //     //call the function
    //     TowerOfHonai(n, "S", "H", "D");
    // }



    //2.print the reversal of the string 
    // public static void RevStr(String s,int i){
    //     if (i==0) {
    //         System.out.println(s.charAt(i));
    //         return;
    //     }

    //     System.out.print(s.charAt(i)+" ");
    //     RevStr(s, i-1);
    // }
    // public static void main(String[] args) {
    //      String s="abcde";
    //      RevStr(s, s.length()-1);
    // }

    

    // //3.print the first and the last occurance of the string
    // public static int first =-1;
    // public static int last =-1;//this works like pre initialized

    // public static void SOcur(String s,int i,char element){
    //     if (i==s.length()) {
    //         System.out.println(first+" "+last);
    //     }
    //     char cuurentchar = s.charAt(i);
    //     if (cuurentchar==element) {
    //         if (first==-1) {
    //             first=i;
    //         }else{
    //             last=i;
    //         }
    //     }
    //     SOcur(s, i+1, element);
    // }
    // public static void main(String[] args) {
    //     String s="abaacdaefaab";
    //     SOcur(s, 0, 'a');
    // }


    // //4.check the array is sorted or not
    // public static boolean Sort(int arr[],int i){
    //     if (i==arr.length-1) {
    //         return true;
    //     }

    //     if (arr[i]<arr[i+1]) {
    //         return Sort(arr, i+1);
    //     }else{
    //         return false;
    //     }
    // }
    // public static void main(String[] args) {
    //     int[] arr={2,3,4,5,8};
    //     System.out.println(Sort(arr, 0));
    // }



    // //5.move all x to the end of the string 
    // //for ex axtbxxyx=atbyxxxx
    // public static void MoveX(int i,String s,String newString,int count){
    //     if (i==s.length()) {
    //         for(int j=0;j<count;j++){
    //             newString+='x';
    //         }
    //         System.out.println(newString);
    //         return;
    //     }

    //     char cuurentchar=s.charAt(i);
    //     if (cuurentchar=='x') {
    //         count++;//count++
    //         MoveX(i+1, s, newString, count);
    //     }else{
    //         newString+=cuurentchar;
    //         MoveX(i+1, s, newString, count);
    //     }
    // }
    // public static void main(String[] args) {
    //     String s="axbtgxyutu";
    //     //call the function
    //     MoveX(0, s, "", 0);
    // }



    // //6.remove all duplicates in the string
    // public static boolean[] atoz=new boolean[26];

    // public static void ReDup(String s,int i, String newString){
    //     if (i==s.length()) {
    //         System.out.println(newString);
    //         return;
    //     }


    //     char currchar=s.charAt(i);
    //     if (atoz[currchar-'a']==true) {
    //         ReDup(s, i+1, newString);
    //     }else{
    //         newString +=currchar;
    //         atoz[currchar-'a']=true;
    //         ReDup(s, i+1, newString);
    //     }
    // }
    // public static void main(String[] args) {
    //     String s="mmanjuuuunaaatuuuh";
    //     ReDup(s, 0, "");
    // }




    // //7.print all the subsequnces of the string
    // public static void SubS(String s,int i,String newString){
    //     if (i==s.length()) {
    //         System.out.println(newString);
    //         return;
    //     }

    //     char currchar = s.charAt(i);

    //     //to be
    //     SubS(s, i+1, newString+currchar);

    //     // to not be
    //     SubS(s, i+1, newString);
    // }
    // public static void main(String[] args) {
    //     String s="abc";
    //     SubS(s, 0, "");
    // }


    //8.this was return in the notes hash set import if want chcek in the notes same as last rogram but import has set and inilized
    




    //9.print keypad combinatrion
    public static String[] Keypad={".","abc","def","ghi","jkl","mno","pqrs","tu","vwx","yz"};

    public static void PCom(int i,String s,String com){
        if (i==s.length()) {
            System.out.println(com);
            return;
        }


        char currchar=s.charAt(i);
        String newString=Keypad[currchar-'0'];

        for(int j=0;j<newString.length();j++){
            PCom(i+1, s, com+newString.charAt(j));
        }
    }

    public static void main(String[] args) {
        String s="23";
        PCom(0, s, "");

        
    }
    
}
