public class Box extends Piece {
    private final Edge top;
    private final Edge bottom;
    private final Edge left;
    private final Edge right;

    /** Construct a box with its four surrounding edges */
    public Box(Edge top, Edge bottom, Edge left, Edge right) {
        super();
        this.top = top;
        this.bottom = bottom;
        this.left = left;
        this.right = right;
    }

    /** Are all 4 surrounding edges claimed? */
    public boolean isClosed() {
        return top.isClaimed() && bottom.isClaimed() && left.isClaimed() && right.isClaimed();
    }

    /**
     * If the box is closed and unclaimed, set owner and return true.
     * Use this after an edge is claimed to assign the box to a player.
     */
    public boolean updateOwnerIfClosed(int playerId) {
        if (isClosed() && getOwner() == 0) {
            setOwner(playerId);
            return true;
        }
        return false;
    }

    @Override
    public String render() {
        return getOwner() == 0 ? " " : String.valueOf(getOwner());
    }
}
