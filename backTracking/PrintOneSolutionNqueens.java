package backTracking;

/**
 * N-QUEENS - PRINT 1 SOLUTION
 *
 * - Check whether the N-Queens problem can be solved.
 * - If a valid arrangement exists, print only ONE solution.
 * - Stop searching once the first valid solution is found.
 *
 * - If no valid arrangement exists, return false.
 * - If a solution is found, return true.
 */

public class PrintOneSolutionNqueens {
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

    public static boolean queens(char chessboard[][],int row){
        //base case 
        // solution is possible
        if(row == chessboard.length){
            count++;
            return true ;
        }

        //for each row, cols me q ko bitha rahe hn
        for(int j=0;j<chessboard.length;j++){
            // if its true then place queen
            if(isSafe(chessboard,row,j)){
                chessboard[row][j] = 'Q';
                // check for no-1 queens solution is possible return true
                if(queens(chessboard, row+1)){
                    return true;
                }
                chessboard[row][j]='x';
            }
        }
        // if there is not possible solution it will give false
        return false;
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
        if(queens(chessboard, 0)){
            System.out.println("solution possible");
            printBoard(chessboard);
        }else{
            System.out.println("not possible");
        }

        // System.out.println("Total number of ways for N Queens="+count);
    }
}
