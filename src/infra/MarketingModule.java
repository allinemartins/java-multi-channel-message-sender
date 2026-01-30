package infra;

import controller.AppMarketingController;
import services.MarketingDispatcher;
import services.ChannelSender;
import services.impl.EmailSender;
import services.impl.SmsSender;
import services.impl.SocialSender;
import services.impl.WhatsAppSender;

import java.util.List;

public class MarketingModule {

    public static AppMarketingController buildController(MarketingView view) {
        List<ChannelSender> senders = List.of(
                new SmsSender(),
                new EmailSender(),
                new SocialSender(),
                new WhatsAppSender()
        );

        MarketingDispatcher dispatcher = new MarketingDispatcher(senders);
        return new AppMarketingController(view, dispatcher);
    }
}
