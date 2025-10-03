public class SlidingPiece extends Piece {
    private int value;

    public SlidingPiece(int value) {
        super();
        this.value = value;
    }

    public int getValue() { return value; }

    @Override
    public String render() {
        return value == 0 ? " " : String.valueOf(value);
    }
}
