public class SubscriberB implements ScoreListener {
    @Override
    public void scoreChanged(ScoreEvent event) {
        System.out.println("Subscriber B received: " + event.getScoreLine());
    }
}
