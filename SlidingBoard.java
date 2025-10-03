public class SlidingBoard extends Board {
    private SlidingPiece[][] grid;

    public SlidingBoard(int size) {
        super(size, size);
        grid = new SlidingPiece[size][size];
        int num = 1;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                grid[r][c] = new SlidingPiece(num < size*size ? num : 0);
                num++;
            }
        }
    }

    @Override
    public void printBoard() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                System.out.printf("%3s", grid[r][c].render());
            }
            System.out.println();
        }
        System.out.println();
    }

    // sliding puzzle specific moves...
}
