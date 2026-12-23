import java.util.ArrayList;
import java.util.List;

// for the next class 21 code is return in the notes and in the leetcode s

public class class20backtracking {
    public static boolean issafe(int row,int col,char[][] board){
        //horizantal line check 
        for(int j=0;j<board.length;j++){
            if (board[row][j]=='Q') {
                return false;
            }
        }
        //vertically 
        for(int i=0;i<board.length;i++){
            if (board[i][col]=='Q') {
                return false;
            }
        }
        //upper left 
        int r=row;
        for(int c=col;c>=0 && r>=0;r--,c--){
            if (board[r][c]=='Q') {
                return false;
            }
        }
        //upper right 
        r= row;
        for(int c=col;c<board.length && r>=0;r--,c++){
            if (board[r][c]=='Q') {
                return false;
            }
        }

        //down left
        r= row;
        for(int c=col;c>=0 && r<board.length;r++,c--){
            if (board[r][c]=='Q') {
                return false;
            }
        }
        //down right
        r= row;
        for(int c=col;c<board.length && r<board.length;r++,c++){
            if (board[r][c]=='Q') {
                return false;
            }
        }
        return true;

    }

    public static void saveboard(char[][] board,List<List<String>> allboard){
        String row="";
        List<String> newboard=new ArrayList<>();

        for(int i=0;i<board.length;i++){
            row="";
            for(int j=0;j<board.length;j++){
                if (board[i][j]=='Q') {
                    row+='Q';
                }else{
                    row+='.';
                }
            }
            newboard.add(row);
        }
        allboard.add(newboard);
    }
    public static void helper(char[][] board,List<List<String>> allboard,int col){
        if (col==board.length) {
            saveboard(board,allboard);
            return;
        }
        for(int row =0;row<board.length;row++){
            if (issafe(row,col,board)) {
                board[row][col]='Q';
                helper(board, allboard, col+1);
                board[row][col]='.';
            }
        }
    }
    public static List<List<String>> sloveNQueen(int n){
        List<List<String>> allboard=new ArrayList<>();
        char[][] board=new char[n][n];

        helper(board, allboard, 0);
        return allboard;
    }
    public static void main(String[] args) {
        int n = 4;
        List<List<String>> answer = sloveNQueen(n);

        for (List<String> board : answer) {
            for (String row : board) {
                System.out.println(row);
            }
            System.out.println();
        }
        System.out.println("Total solutions: " + answer.size());


        
    }
}
