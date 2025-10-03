public class Player {
    private String name;
    private int id;     // unique identifier (e.g., 1 or 2)
    private int score;  // used for games like Dots and Boxes

    public Player(String name, int id) {
        this.name = name;
        this.id = id;
        this.score = 0;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int points) {
        this.score += points;
    }

    public void resetScore() {
        this.score = 0;
    }

    @Override
    public String toString() {
        return "Player " + id + " (" + name + ") - Score: " + score;
    }
}
