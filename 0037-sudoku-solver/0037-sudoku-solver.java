class Solution {
    boolean isSafe(char[][] board, char value, int row, int col) {
        //same row pr chek kr 
        for (int coll = 0; coll < 9; coll++) {

            if (board[row][coll] == value) {

                return false;
            }
        }
        //same col pr cheak kr bhai
        for (int roww = 0; roww < 9; roww++) {

            if (board[roww][col] == value) {

                return false;
            }
        }
        //sabse hardest part check 3*3 box me value h ya nahi
        int nrow = row - row % 3;
        int ncol = col - col % 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[nrow + i][ncol + j] == value) {
                    return false;
                }
            }
        }
        return true;

    }

    static boolean emptyCell(char[][] board, int[] empty) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    empty[0] = i;
                    empty[1] = j;
                    return true;
                }
            }
        }
        return false;
    }

    boolean solve(char[][] board){
        //find empty index in board
       // int []empty=new int[2];
      // if(emptyCell(board,empty)){
      //  int row=empty[0];
      //  int col=empty[1];
      int[] empty = new int[2];

        if(!emptyCell(board, empty)){
             return true;
        }

int row = empty[0];
int col = empty[1];

       

    for(

    int i = 1;i<=9;i++)
    {
        char value = (char) (i + '0');
        if (isSafe(board, value, row, col)) {
            board[row][col] = value;

            if (solve(board) == true) {
                return true;
            }
            board[row][col] = '.';
        }

    }return false;

}

    public void solveSudoku(char[][] board) {
        solve(board);
    }
}