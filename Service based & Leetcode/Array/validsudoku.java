import java.util.HashSet;

public class validsudoku {
    public static void main(String[] args) {
        char[][] board = new char[][]{{'5', '3', '.', '.', '7', '.', '.', '.', '.'}, {'6', '.', '.', '1', '9', '5', '.', '.', '.'}, {'.', '9', '8', '.', '.', '.', '.', '6', '.'}, {'8', '.', '.', '.', '6', '.', '.', '.', '3'}, {'4', '.', '.', '8', '.', '3', '.', '.', '1'}, {'7', '.', '.', '.', '2', '.', '.', '.', '6'}, {'.', '6', '.', '.', '.', '.', '2', '8', '.'}, {'.', '.', '.', '4', '1', '9', '.', '.', '5'}, {'.', '.', '.', '.', '8', '.', '.', '7', '9'}};
        boolean validsudoku=true;
        
        for(int row=0;row<9;row+=3){
            for(int col=0;col<9;col+=3){
                HashSet<Character> boxes=new HashSet<>();
                for(int i=0;i<3;i++){
                    
                    for(int j=0;j<3;j++){
                        char value=board[row+i][col+j];
                        if(value!='.'){
                            if(boxes.contains(value)){
                                validsudoku=false;
                                System.out.println(validsudoku);
                                return;
                            }
                            boxes.add(value);
                        }
                    }
                }
            }

        }
        for(int i=0;i<board.length;i++){
            HashSet<Character> rows=new HashSet<>();
            for(int j=0;j<board[i].length;j++){
                char val=board[i][j];
                if(val!='.'){
                    if(rows.contains(val)){
                        validsudoku=false;
                        System.out.println(validsudoku);
                        return;

                    }
                    rows.add(val);
                }

            }

        }
        for(int i=0;i<board.length;i++){
            HashSet<Character> columns=new HashSet<>();
            for(int j=0;j<board[i].length;j++){
                char val=board[j][i];
                if(val!='.'){
                    if(columns.contains(val)){
                        validsudoku=false;
                        System.out.println(validsudoku);
                        return;
                    }
                    columns.add(val);
                }
            }
        }
        System.out.println(validsudoku);

    }
    
}
