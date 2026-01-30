package infra;

import domain.ChannelType;
import domain.SendResult;

import java.util.List;
import java.util.Scanner;

public class ConsoleMarketingView implements MarketingView {

    private final Scanner sc = new Scanner(System.in);

    @Override
    public String askMessage() {
        System.out.print("Message: ");
        return sc.nextLine();
    }

    @Override
    public ChannelType askChannel() {
        System.out.println("Choice the channel:");
        for (ChannelType t : ChannelType.values()) {
            System.out.println(t.id() + " - " + t.label());
        }

        System.out.print("Option: ");
        String raw = sc.nextLine();

        try {
            int id = Integer.parseInt(raw.trim());
            return ChannelType.fromId(id);
        } catch (NumberFormatException e) {
            return ChannelType.EVERYTHING;
        }
    }

    @Override
    public void showResults(List<SendResult> results) {
        System.out.println("\n=== RESULTS ===");
        for (SendResult r : results) {
            System.out.println("- " + r.getChannel().label() + ": " +
                    (r.isSuccess() ? "OK" : "FAILS") +
                    " (" + r.getDetails() + ")");
        }
    }
}
