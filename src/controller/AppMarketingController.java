package controller;

import domain.ChannelType;
import domain.SendResult;
import services.MarketingDispatcher;
import infra.MarketingView;

import java.util.List;

public class AppMarketingController {

    private final MarketingView view;
    private final MarketingDispatcher dispatcher;

    public AppMarketingController(MarketingView view, MarketingDispatcher dispatcher) {
        this.view = view;
        this.dispatcher = dispatcher;
    }

    public void run() {
        String message = view.askMessage();
        ChannelType target = view.askChannel();

        List<SendResult> results = dispatcher.dispatch(message, target);
        view.showResults(results);
    }
}
