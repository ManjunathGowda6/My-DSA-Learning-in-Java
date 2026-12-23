import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class solution {
    // public static void main(String[] args) {
    //     /*
    //     1:You are given an array of integers nums and an integer target,
    //     return indices of the two numbers such that they add up to target
    //     */
    //     Scanner sc = new Scanner(System.in);
    //     int size = sc.nextInt();
    //     int[] nums = new int[size];
    //     for(int i=0;i<nums.length;i++){
    //         nums[i]=sc.nextInt();
    //     }
    //     int target=sc.nextInt();

    //     for(int i=0;i<nums.length;i++){
    //         for(int j=i+1;j<nums.length;j++){
    //             if (nums[i]+nums[j]==target) {
    //                 System.out.println("the index values are:"+i+","+j);
    //             }
    //         }
    //     }
    // }

    //in leetcode 

    // public int[] twoSum(int[] nums, int target) {
    //     for (int i = 0; i < nums.length; i++) {
    //         for (int j = i + 1; j < nums.length; j++) {
    //             if (nums[i] + nums[j] == target) {
    //                 return new int[]{i, j};
    //             }
    //         }
    //     }
    //     return new int[]{};   // required, Java needs a return on every path
    // }






    public static boolean isSafe(int row, int col, char[][] board) {
        // horizontal
        for (int j = 0; j < board.length; j++) {
            if (board[row][j] == 'Q') {
                return false;
            }
        }
        // vertical
        for (int i = 0; i < board.length; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }
        // upper left
        int r = row;
        for (int c = col; c >= 0 && r >= 0; r--, c--) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        // upper right
        r = row;
        for (int c = col; c < board.length && r >= 0; r--, c++) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        // down left
        r = row;
        for (int c = col; c >= 0 && r < board.length; r++, c--) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        // down right
        r = row;
        for (int c = col; c < board.length && r < board.length; r++, c++) {
            if (board[r][c] == 'Q') {
                return false;
            }
        }
        return true;
    }

    public static void saveBoard(char[][] board, List<List<String>> allBoards) {
        List<String> newBoard = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            String row = "";
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] == 'Q') {
                    row += 'Q';
                } else {
                    row += '.';
                }
            }
            newBoard.add(row);
        }
        allBoards.add(newBoard);
    }

    public static void helper(char[][] board, List<List<String>> allBoards, int col) {
        if (col == board.length) {            // all queens placed
            saveBoard(board, allBoards);
            return;
        }
        for (int row = 0; row < board.length; row++) {
            if (isSafe(row, col, board)) {
                board[row][col] = 'Q';                // place
                helper(board, allBoards, col + 1);    // go to the next column
                board[row][col] = '.';                // backtrack (undo)
            }
        }
    }

    public static List<List<String>> nQueen(int n) {
        List<List<String>> allBoards = new ArrayList<>();
        char[][] board = new char[n][n];

        helper(board, allBoards, 0);
        return allBoards;
    }

    public static void main(String[] args) {
        int n = 4;
        List<List<String>> answer = nQueen(n);

        for (List<String> board : answer) {
            for (String row : board) {
                System.out.println(row);
            }
            System.out.println();
        }
        System.out.println("Total solutions: " + answer.size());
    }
}
    


