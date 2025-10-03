public class Edge extends Piece {
    public Edge() { super(); }

    /** true if this edge has been claimed by a player */
    public boolean isClaimed() {
        return getOwner() != 0;
    }

    /** claim the edge for playerId; returns true if claim succeeded */
    public boolean claim(int playerId) {
        if (isClaimed()) return false;
        setOwner(playerId);
        return true;
    }

    @Override
    public String render() {
        // horizontal/vertical display is handled by the board print logic;
        // this returns the interior rendering used by the board when composing lines.
        return isClaimed() ? "───" : "   ";
    }
}
