class Solution {
    //check empty or base case hit
    boolean isEmpty(char[][]board,int []empty){
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j]=='.'){
                    empty[0]=i;
                    empty[1]=j;
                    return true;
                }
            }
        }
        return false;
    }
    //check is safe to place value
    boolean isSafe(char[][]board,int row,int col,char value){
        //chekc row 

        for(int i=0; i<9; i++){
            if(board[row][i]==value){
                return false;
            }
        }
        //check col
        for(int i=0; i<9; i++){
            if(board[i][col]==value){
                return false;
            }
        }
        //check 3*3 box
        int nrow=row-row%3;
        int ncol=col-col%3;
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                if(board[nrow+i][ncol+j]==value){
                    return false;
                }
            }
        }
        return true;
    }

    boolean solve(char[][] board){
        int empty[]=new int[2];

        if(!isEmpty(board,empty)){
            return true;
        }

        int row=empty[0];
        int col=empty[1];

        for(int i=1; i<=9; i++){
            char value=(char)(i+'0');
            if(isSafe(board,row,col,value)){
                board[row][col]=value;
                if(solve(board)==true){
                    return true;
                }
                board[row][col]='.';
            }
        }
        return false;
    }
    public void solveSudoku(char[][] board) {
        solve(board);
    }
}