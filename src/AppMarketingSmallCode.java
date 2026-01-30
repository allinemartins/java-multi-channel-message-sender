import java.util.*;

public class AppMarketingSmallCode {

    static int count = 0;
    static String lastChannel = "";
    static boolean debugMode = true;

    public static void main(String[] args) {

        System.out.println("APP with code smell");
        Scanner sc = new Scanner(System.in);
        System.out.print("Message: ");
        String message = sc.nextLine();

        List<String> channels = new ArrayList<>();
        channels.add("sms");
        channels.add("email");
        channels.add("social");
        channels.add("whatsapp");
        channels.add("wpp");
        channels.add("network");

        if (message != null && message.contains("test")) {
            channels.add("sms");
            channels.add("sms");
        }

        System.out.println("Send to: " + channels);

        for (int i = 0; i < channels.size(); i++) {
            String c = channels.get(i);

            try {

                if (c != null) c = c.trim();
                if (c == null) c = "sms";

                if (debugMode)
                    System.out.println("channel=" + c + " len=" + (message == null ? -1 : message.length()));

                if (message == "") {
                    System.out.println("empty message");
                }

                if (c.equalsIgnoreCase("sms")) {
                    System.out.println("[SMS] " + message);

                } else if (c.equalsIgnoreCase("email")) {
                    System.out.println("[EMAIL] " + message);

                } else if (c.equalsIgnoreCase("social") || c.equalsIgnoreCase("network")) {
                    String post = message;
                    if (post != null && post.length() > 12) {
                        post = post.substring(0, 12);
                    }
                    System.out.println("[SOCIAL] " + post);

                } else if (c.equalsIgnoreCase("whatsapp") || c.equalsIgnoreCase("wpp")) {
                    System.out.println("[WHATSAPP] " + message);
                    if (message != null && message.length() % 2 == 0) {
                        throw new RuntimeException("error");
                    }

                } else {
                    System.out.println("[SMS] " + message);
                }

                count++;
                lastChannel = c;

                if (count % 3 == 0) {
                    System.out.println("count=" + count);
                }

            } catch (Exception e) {
                System.out.println("error " + c);
            }
        }

        System.out.println("fim " + count + " " + lastChannel);
        sc.close();
    }
}
