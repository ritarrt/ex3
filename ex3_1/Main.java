import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ScoreSource source = new ScoreSource();

        SubscriberA subA = new SubscriberA();
        SubscriberB subB = new SubscriberB();

        source.addScoreListener(subA);
        source.addScoreListener(subB);

        Scanner scanner = new Scanner(System.in);
        String line;

        System.out.println("Enter football result (Enter empty line to quit):");

        while (true) {
            System.out.print("Enter score: ");
            line = scanner.nextLine();
            if (line.trim().isEmpty()) {
                System.out.println("Exiting...");
                break;
            }
            source.setScoreLine(line);
        }

        scanner.close();
    }
}
