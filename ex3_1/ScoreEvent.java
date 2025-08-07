public class ScoreEvent {
    private final String scoreLine;

    public ScoreEvent(String scoreLine) {
        this.scoreLine = scoreLine;
    }

    public String getScoreLine() {
        return scoreLine;
    }
}
