class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j]!='.'){
                    //checking the horizontal row
                    Character c = board[i][j];
                    int digit = Integer.parseInt(c.toString());
                    for(int index = 0; index<9; index++){
                        if(index!=i && board[index][j] == c){
                            return false;
                        }
                    }
                    //checking vertical column
                    for(int index = 0; index<9; index++){
                        if(index!=j && board[i][index] == c){
                            return false;
                        }
                    }
                    //checking the box
                    //0,1,2 - 3,4,5 - 6,7,8
                    int row = i/3;
                    int col = j/3;

                    for(int ri = row*3; ri<row+3; ri++){
                        for(int ci = col*3; ci<col+3; ci++){
                            if(ri!=i && ci!=j){
                                if(board[ri][ci]==c)
                                    return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
