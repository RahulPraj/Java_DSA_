package backTracking;
/**
 * N-QUEENS - COUNT WAYS
 *
 * Count the total number of ways in which we can solve
 * the N-Queens problem.
 *
 * In other words, find the total number of valid arrangements
 * in which N queens can be placed on an N x N chessboard
 * such that no two queens can attack each other.
 */

public class CountNwaysForQueens {
    public static boolean isSafe(char chessboard[][],int row,int col){
        // vertical up direction
        for(int i = row-1; i>=0; i--){
            if(chessboard[i][col] == 'Q'){
                return false;
            }
        }

        //digonal left up direction
        for(int i = row-1, j=col-1; i>=0 && j>=0; i--,j--){
            if(chessboard[i][j] == 'Q'){
                return false;
            }
        }
        //digonal right up direction
        for(int i = row-1,j=col+1; i>=0 && j<chessboard.length; i--,j++){
            if(chessboard[i][j] == 'Q'){
                return false;
            }
        }
        return true;
    }

    public static void queens(char chessboard[][],int row){
        //base case 
        if(row == chessboard.length){
            count++;
            return ;
        }

        //for each row, cols me q ko bitha rahe hn
        for(int j=0;j<chessboard.length;j++){
            // if its true then place queen
            if(isSafe(chessboard,row,j)){
                chessboard[row][j] = 'Q';
                queens(chessboard, row+1);
                chessboard[row][j]='x';
            }
        }
    }

    // static variable to count n ways.
    static int count = 0;

    // print board
    public static void printBoard(char chessboard[][]){
        System.out.println("---------------chessboard------------");
        for(int i = 0; i<chessboard.length;i++){
            for(int j=0;j<chessboard.length;j++){
                System.out.print(chessboard[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        
        int n = 4;
        char chessboard[][] = new char[n][n];
        // initialize kr raha hun
        for(int i = 0;i<n;i++){
            for(int j=0;j<n;j++){
                chessboard[i][j] = 'x';
            }
        }

        //calling my queens 
        queens(chessboard, 0);
        System.out.println("Total number of ways for N Queens="+count);
    }
}
