package infra;

import domain.ChannelType;
import domain.SendResult;

import java.util.List;

public interface MarketingView {
    String askMessage();
    ChannelType askChannel();
    void showResults(List<SendResult> results);
}
