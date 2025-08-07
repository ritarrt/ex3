public class SubscriberA implements ScoreListener {
    @Override
    public void scoreChanged(ScoreEvent event) {
        System.out.println("Subscriber A received: " + event.getScoreLine());
    }
}
