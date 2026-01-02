public class Board {

    int size;
    char[][] grid;

    Board(int N){
        this.size=N;
        this.grid = new char[N][N];
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                grid[i][j]=' ';
            }
        }
    }

    public int getSize(){
        return size;
    }

    public char[][] getGrid(){
        return grid;
    }

    public void print(){
        for(int i=0;i<size;i++){
            System.out.print(" | ");
            for(int j=0;j<size;j++) {
                System.out.print(grid[i][j] + " | ");
            }
            System.out.println();
        }
    }


    public boolean isValidMove(int x, int y){

        return (x>=0 && x<size  && y>=0 && y<size && grid[x][y]==' ') ;
    }

    public void makeMove(Player player, int x, int y){
        grid[x][y]=player.getSymbol().toString().charAt(0);
    }

    public boolean checkRows(){
        for(int i=0;i<size;i++) {
            for (int j = 1; j < size; j++) {
                if (grid[i][j]!=grid[i][0] || grid[i][j]==' ') break;
                if (j == size - 1) return true;
            }
        }
        return false;
    }

    public boolean checkColumns(){
        for(int i=0;i<size;i++){
            for(int j=1;j<size;j++){
                if(grid[j][i]!=grid[0][i] || grid[j][i]==' ') break;
                if(j==size-1) return true;
            }
        }
        return false;
    }

    public boolean checkDiagonals(){
        int cnt=0;
        for(int i=1;i<size;i++){
            if(grid[i][i] != grid[0][0] || grid[i][i]==' ') break;
            cnt++;
        }
        if(cnt==size-1) return true;

        cnt=0;
        for(int i=1;i<size;i++){
            if(grid[i][size-1-i] != grid[0][size-1] || grid[i][size-i-1]==' ') break;
            cnt++;
        }
        return cnt==size-1;
    }

    public boolean isBoardFull(){
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                if(grid[i][j]==' ') return false;
            }
        }
        return true;
    }

    public GameStatus checkStatus(){
        // rows
        if(checkRows()){
            System.out.println("Row Win");
            return GameStatus.WIN;
        }
        // columns
        if(checkColumns()) {
            System.out.println("Column Win");
            return GameStatus.WIN;
        }
        // diagonals
        if(checkDiagonals()) {
            System.out.println("Diagonal Win");
            return GameStatus.WIN;
        }
        // draw
        if(isBoardFull()){
            return GameStatus.DRAW;
        }
        return GameStatus.IN_PROGRESS;
    }
}
