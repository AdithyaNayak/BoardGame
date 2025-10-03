public class DotsAndBoxesBoard extends Board {
    private final Edge[][] hEdges; // (rows+1) x cols
    private final Edge[][] vEdges; // rows x (cols+1)
    private final Box[][] boxes;   // rows x cols

    public DotsAndBoxesBoard(int rows, int cols) {
        super(rows, cols);

        hEdges = new Edge[rows + 1][cols];
        vEdges = new Edge[rows][cols + 1];
        boxes  = new Box[rows][cols];

        // initialize all edges
        for (int r = 0; r <= rows; r++) {
            for (int c = 0; c < cols; c++) {
                hEdges[r][c] = new Edge();
            }
        }
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c <= cols; c++) {
                vEdges[r][c] = new Edge();
            }
        }

        // initialize each box with references to its four surrounding edges
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                boxes[r][c] = new Box(
                    hEdges[r][c],     // top
                    hEdges[r + 1][c], // bottom
                    vEdges[r][c],     // left
                    vEdges[r][c + 1]  // right
                );
            }
        }
    }

    @Override
    public void printBoard() {
        // prints rows of dots/edges/boxes using Edge.render() and Box.render()
        for (int r = 0; r < rows; r++) {
            // horizontal edges row
            for (int c = 0; c < cols; c++) {
                System.out.print("+");
                System.out.print(hEdges[r][c].render());
            }
            System.out.println("+");

            // vertical edges + box contents row
            for (int c = 0; c < cols; c++) {
                System.out.print(vEdges[r][c].isClaimed() ? "|" : " ");
                System.out.print(" " + boxes[r][c].render() + " ");
            }
            System.out.println(vEdges[r][cols].isClaimed() ? "|" : " ");
        }

        // final horizontal edge row
        for (int c = 0; c < cols; c++) {
            System.out.print("+");
            System.out.print(hEdges[rows][c].render());
        }
        System.out.println("+");
    }

    /**
     * Claim an edge (horizontal==true) or vertical (false). Returns true if this move completed at least one box.
     */
    public boolean claimEdge(boolean horizontal, int r, int c, int player) {
        // validate indexes (optional - you can throw or return false)
        if (horizontal) {
            if (r < 0 || r > rows || c < 0 || c >= cols) return false;
        } else {
            if (r < 0 || r >= rows || c < 0 || c > cols) return false;
        }

        Edge edge = horizontal ? hEdges[r][c] : vEdges[r][c];
        if (edge.isClaimed()) return false; // already claimed

        edge.claim(player);

        boolean scored = false;
        if (horizontal) {
            if (r > 0 && boxes[r - 1][c].updateOwnerIfClosed(player)) scored = true;
            if (r < rows && boxes[r][c].updateOwnerIfClosed(player)) scored = true;
        } else {
            if (c > 0 && boxes[r][c - 1].updateOwnerIfClosed(player)) scored = true;
            if (c < cols && boxes[r][c].updateOwnerIfClosed(player)) scored = true;
        }
        return scored;
    }

    /** Convenience overload that accepts 'H'/'V' */
    public boolean claimEdge(char orientation, int r, int c, int player) {
        boolean horizontal = (orientation == 'H' || orientation == 'h');
        return claimEdge(horizontal, r, c, player);
    }

    public int countScore(int player) {
        int s = 0;
        for (int rr = 0; rr < rows; rr++) {
            for (int cc = 0; cc < cols; cc++) {
                if (boxes[rr][cc].getOwner() == player) s++;
            }
        }
        return s;
    }

    public boolean isFull() {
        for (int rr = 0; rr < rows; rr++) {
            for (int cc = 0; cc < cols; cc++) {
                if (boxes[rr][cc].getOwner() == 0) return false;
            }
        }
        return true;
    }
}
