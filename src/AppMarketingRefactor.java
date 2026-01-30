import controller.AppMarketingController;
import infra.ConsoleMarketingView;
import infra.MarketingModule;

public class AppMarketingRefactor {
    public static void main(String[] args) {
        ConsoleMarketingView view = new ConsoleMarketingView();
        AppMarketingController controller = MarketingModule.buildController(view);

        controller.run();
    }
}