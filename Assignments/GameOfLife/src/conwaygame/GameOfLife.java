package conwaygame;
import java.util.ArrayList;
/**
 * Conway's Game of Life Class holds various methods that will
 * progress the state of the game's board through it's many iterations/generations.
 *
 * Rules 
 * Alive cells with 0-1 neighbors die of loneliness.
 * Alive cells with >=4 neighbors die of overpopulation.
 * Alive cells with 2-3 neighbors survive.
 * Dead cells with exactly 3 neighbors become alive by reproduction.

 * @author Seth Kelley
 * @author Maxwell Goldberg
 * 
 */
public class GameOfLife {

    // Instance variables
    private static final boolean ALIVE = true;
    private static final boolean  DEAD = false;

    private boolean[][] grid;    // The board has the current generation of cells
    private int totalAliveCells; // Total number of alive cells in the grid (board)

    /**
    * Default Constructor which creates a small 5x5 grid with five alive cells.
    * This variation does not exceed bounds and dies off after four iterations.
    */
    public GameOfLife() {
        grid = new boolean[5][5];
        totalAliveCells = 5;
        grid[1][1] = ALIVE;
        grid[1][3] = ALIVE;
        grid[2][2] = ALIVE;
        grid[3][2] = ALIVE;
        grid[3][3] = ALIVE;
    }

    /**
    * Constructor used that will take in values to create a grid with a given number
    * of alive cells
    * @param file is the input file with the initial game pattern formatted as follows:
    * An integer representing the number of grid rows, say r
    * An integer representing the number of grid columns, say c
    * Number of r lines, each containing c true or false values (true denotes an ALIVE cell)
    */
    public GameOfLife (String file) {
        totalAliveCells = 0;
        StdIn.setFile(file);
        int row = StdIn.readInt();
        int col = StdIn.readInt();
        grid = new boolean[row][col];
        for (int i = 0; i < row; i ++){
            for (int j = 0; j < col; j ++){
                if (StdIn.readBoolean() == true){
                    grid[i][j] = ALIVE;
                    totalAliveCells += 1;
                }
                else{
                    grid[i][j] = DEAD;
                }
            }
        }
    }

    /**
     * Returns grid
     * @return boolean[][] for current grid
     */
    public boolean[][] getGrid () {
        return grid;
    }
    
    /**
     * Returns totalAliveCells
     * @return int for total number of alive cells in grid
     */
    public int getTotalAliveCells () {
        return totalAliveCells;
    }

    /**
     * Returns the status of the cell at (row,col): ALIVE or DEAD
     * @param row row position of the cell
     * @param col column position of the cell
     * @return true or false value "ALIVE" or "DEAD" (state of the cell)
     */
    public boolean getCellState (int row, int col) {
        if ((row < grid.length)&&(col < grid[0].length)&&(col >= 0)&&(row >= 0)){
            return grid[row][col];
        }
        else{
            return DEAD;
        }
    }

    /**
     * Returns true if there are any alive cells in the grid
     * @return true if there is at least one cell alive, otherwise returns false
     */
    public boolean isAlive () {
        if(getTotalAliveCells() != 0){
            return ALIVE;
        }
        else{
            return DEAD; 
        }
    }

    /**
     * Determines the number of alive cells around a given cell.
     * Each cell has 8 neighbor cells which are the cells that are 
     * horizontally, vertically, or diagonally adjacent.
     * 
     * @param col column position of the cell
     * @param row row position of the cell
     * @return neighboringCells, the number of alive cells (at most 8).
     */
    public int numOfAliveNeighbors (int row, int col) {
        int count = 0;
        for (int i = -1; i <= 1; i ++){
            for (int j = -1; j <= 1; j++){
                if((row + i < 0) || (col + j < 0)){
                    if ((row + i < 0) && (col + j < 0)){
                        if(getCellState(grid.length-1, grid[row].length-1) == ALIVE){
                            count += 1;
                        }
                    }
                    else{
                        if ((row + i < 0) && ((col + j >= 0) && (col + j < grid[row].length))){
                            if (getCellState(grid.length -1, col + j) == ALIVE){
                                count += 1;
                            }
                        }
                        else if ((col +j <0) && ((row + i >= 0) && (row + i < grid.length))){
                            if (getCellState(row + i , grid[row].length-1)){
                                count += 1;
                            }
                        }
                        else if ((row + i < 0) && (col + j == grid[row].length)){
                            if (getCellState(grid.length-1, 0) == ALIVE){
                                count +=  1;
                            }
                        }
                        else if ((row + i == grid.length) && (col + j < 0)){
                            if (getCellState(0, grid[row].length-1) == ALIVE){
                                count += 1;
                            }
                        }
                    }
                }
                if ((row + i == grid.length) || (col + j == grid[row].length)){
                    if ((row + i == grid.length) && (col + j == grid[row].length)){
                        if (getCellState(0, 0) == ALIVE){
                            count += 1;
                        }
                    }
                    else{
                        if ((row + i == grid.length) && ((col + j >= 0) && (col + j < grid[row].length))){
                            if(getCellState(0, col + j) == ALIVE){
                                count += 1;
                            }
                        }
                        if ((col + j == grid[row].length) && ((row + i >= 0) && (row + i < grid.length))){
                            if(getCellState(row + i, 0)){}
                        }
                    }
                }

                else if (getCellState(row + i, col + j) == ALIVE){
                    count += 1;
                }
            }
        }
        
        if (getCellState(row, col) == ALIVE){
            count -= 1;
        }
        return count; 
    }

    /**
     * Creates a new grid with the next generation of the current grid using 
     * the rules for Conway's Game of Life.
     * 
     * @return boolean[][] of new grid (this is a new 2D array)
     */
    public boolean[][] computeNewGrid () {
        boolean [][] newGrid = getGrid();
        
        for (int row = 0; row < grid.length; row ++){
            for (int col = 0; col < grid[row].length; col ++){
                // RULE 1
                // Alive cells with no neighbors or one neighbor die of loneliness.
                if ((getCellState(row, col) == ALIVE) && (numOfAliveNeighbors(row, col) == 0 || numOfAliveNeighbors(row, col) == 1)){
                    newGrid[row][col] = DEAD;
                }
                // RULE 2
                // Dead cells with exactly three neighbors become alive by reproduction.
                if ((getCellState(row, col) == DEAD) && (numOfAliveNeighbors(row, col) == 3)){
                    newGrid[row][col] = ALIVE;
                }
                // RULE 3
                // Alive cells with two or three neighbors survive.
                if ((getCellState(row, col) == ALIVE) && (numOfAliveNeighbors(row, col) == 2 || numOfAliveNeighbors(row, col) == 3)){
                    newGrid[row][col] = ALIVE;
                }
                // RULE 4 
                // Alive cells with four or more neighbors die of overpopulation.
                if ((getCellState(row, col) == ALIVE) && (numOfAliveNeighbors(row, col) >= 4)){
                    newGrid[row][col] = DEAD;
                }
            }
        }
        return newGrid;
    }

    /**
     * Updates the current grid (the grid instance variable) with the grid denoting
     * the next generation of cells computed by computeNewGrid().
     * 
     * Updates totalAliveCells instance variable
     */
    public void nextGeneration () {
        boolean [][] nextGen = computeNewGrid(); 
        totalAliveCells = 0;
        for (int row = 0; row < grid.length; row ++){
            for (int col = 0; col < grid[0].length; col ++){
                if (nextGen[row][col] == ALIVE){
                    totalAliveCells += 1;
                }
                grid[row][col] = nextGen[row][col];
            }
        }
    }

    /**
     * Updates the current grid with the grid computed after multiple (n) generations. 
     * @param n number of iterations that the grid will go through to compute a new grid
     */
    public void nextGeneration (int n) {
        while (n > 0){
            nextGeneration();
            n -= 1;
        }
    }

    /**
     * Determines the number of separate cell communities in the grid
     * @return the number of communities in the grid, communities can be formed from edges
     */
    public int numOfCommunities() {
        //int communities = 0;
        int row = grid.length;    //number of rows
        int col = grid[0].length; //number of cols
        WeightedQuickUnionUF uf = new WeightedQuickUnionUF(row, col);
        ArrayList <Integer> groups = new ArrayList<>();

        for(int r = 0; r < row; r ++){
            for (int c = 0; c < col; c ++){
                if (getCellState(r, c) == ALIVE && numOfAliveNeighbors(r, c) != 0){
                    if((r - 1 < 0) || (c - 1 < 0)){
                        if ((r - 1 < 0) && (c - 1 < 0)){
                            if(getCellState(grid.length-1, grid[0].length-1) == ALIVE){
                                uf.union(r, c, grid.length-1, grid[0].length-1);
                            }
                        }
                        else{
                            if ((r -1 < 0) && (c + 1 < grid[0].length)){
                                if (getCellState(grid.length -1, c + 1) == ALIVE){
                                    uf.union(r, c, grid.length -1, c + 1);
                                }
                            }
                            else if ((r -1 < 0) && (c - 1 >= 0)){
                                if (getCellState(grid.length -1, c - 1) == ALIVE){
                                    uf.union(r, c, grid.length -1, c - 1);
                                }
                            }
                            else if ((c - 1 <0) && (r + 1 < grid.length)){
                                if (getCellState(r + 1, grid[0].length-1) == ALIVE){
                                   uf.union(r, c, r + 1, grid[0].length-1);
                                }
                            }
                            else if ((c - 1 < 0) && (r - 1 >= 0)){
                                if (getCellState(r - 1, grid[0].length-1) == ALIVE){
                                   uf.union(r, c, r - 1, grid[0].length-1);
                                } 
                            }
                            else if ((r - 1 < 0) && (c + 1 == grid[0].length)){
                                if (getCellState(grid.length-1, 0) == ALIVE){
                                    uf.union(r, c, grid.length-1, 0);
                                }
                            }
                            else if ((r + 1 == grid.length) && (c - 1 < 0)){
                                if (getCellState(0, grid[0].length-1) == ALIVE){
                                    uf.union(r, c, 0, grid[0].length-1);
                                }
                            }
                        }
                    }
                    if ((r + 1 == grid.length) || (c + 1 == grid[0].length)){
                        if ((r + 1 == grid.length) && (c + 1 == grid[0].length)){
                            if (getCellState(0, 0) == ALIVE){
                                uf.union(r, c, 0, 0);
                            }
                        }
                        else{
                            if ((r + 1 == grid.length) && (c + 1 < grid[row].length)){
                                if(getCellState(0, c + 1) == ALIVE){
                                    uf.union(r, c, 0, c + 1);
                                }
                            }
                            else if ((r + 1 == grid.length) && (c - 1 >= 0)){
                                if(getCellState(0, c - 1) == ALIVE){
                                    uf.union(r, c, 0, c - 1);
                                }
                            }
                            else if ((c + 1 == grid[0].length) && (r + 1 < grid.length)){
                                if(getCellState(r + 1, 0)){
                                    uf.union(r, c, r + 1, 0);
                                }
                            }
                            else if ((c + 1 == grid[0].length) && (r - 1 >= 0)){
                                if(getCellState(r - 1, 0)){
                                    uf.union(r, c, r - 1, 0);
                                }
                            }
                        }
                    }
                    if ((r - 1 >= 0) && (c -1 >=0) && (r + 1 < grid.length) &&(c + 1 < grid[0].length)){
                         if (getCellState(r-1, c-1) == ALIVE){
                            uf.union(r, c, r-1, c-1);
                        }
                         if (getCellState(r-1, c) == ALIVE){
                            uf.union(r, c, r-1, c);
                        }
                         if (getCellState(r -1, c + 1) == ALIVE){
                            uf.union(r, c, r-1, c+1);
                        }
                         if (getCellState(r, c - 1) == ALIVE){
                            uf.union(r, c, r, c-1);
                        }
                         if (getCellState(r, c + 1) == ALIVE){
                            uf.union(r, c, r, c+1);
                        }
                         if (getCellState(r + 1, c - 1) == ALIVE){
                            uf.union(r, c, r+1, c-1);
                        }
                         if (getCellState(r + 1, c) == ALIVE){
                            uf.union(r, c, r+1, c);
                        }
                         if (getCellState(r + 1, c + 1) == ALIVE){
                            uf.union(r, c, r+1, c+1);
                        }
                    }     
                }
                else if (getCellState(r, c) == ALIVE && numOfAliveNeighbors(r, c) == 0){
                    uf.union(r, c, r, c);
                }
                
                groups.add(uf.find(r,c));
            }
        }

        return groups.size();
    }
}


