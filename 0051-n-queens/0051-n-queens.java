class Solution {
    static boolean isSafe(int row,int coldex,char board[][],int n){
        //left horijontal
        int nrow=row;
        int ncol=coldex;
        while(ncol>=0){
            if(board[nrow][ncol]=='Q'){
                return false;
            }
            ncol--;
        }
        //left upper diagonal
        nrow=row;
        ncol=coldex;

        while(nrow>=0&&ncol>=0){
            if(board[nrow][ncol]=='Q'){
                return false;
            }
            nrow--;
            ncol--;
        }
        //left lower diagonal
        nrow=row;
        ncol=coldex;
        while(nrow<n&&ncol>=0){
            if(board[nrow][ncol]=='Q'){
                return false;
            }
            nrow++;
            ncol--;
        }
        return true;
    }
    void solve(char board[][],List<List<String>>ans,int coldex,int n){
        if(coldex>=n){
            List<String>temp=new ArrayList<>();
            for(int i=0; i<n; i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;

        }
        for(int row=0; row<n; row++){
            if(isSafe(row,coldex,board,n)){
                board[row][coldex]='Q';
                solve(board,ans,coldex+1,n);
                board[row][coldex]='.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        char board[][]=new char[n][n];
        for(int i=0; i<n; i++){
            Arrays.fill(board[i],'.');
        }
        List<List<String>>ans=new ArrayList<>();
        int coldex=0;
        solve(board,ans,coldex,n);
        return ans;


    }
}