public abstract class Piece {
    protected int owner; // 0 = none, 1 = player1, 2 = player2

    public Piece() {
        this.owner = 0;
    }

    public int getOwner() { return owner; }
    public void setOwner(int owner) { this.owner = owner; }

    public abstract String render(); // for printing board state
}
