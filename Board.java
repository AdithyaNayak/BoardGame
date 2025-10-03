public abstract class Board {
    protected int rows, cols;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
    }

    public abstract void printBoard();
}
