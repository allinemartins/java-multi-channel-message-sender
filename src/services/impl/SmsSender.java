package services.impl;

import domain.ChannelType;
import domain.SendResult;
import services.ChannelSender;

public class SmsSender implements ChannelSender {

    @Override
    public ChannelType type() {
        return ChannelType.SMS;
    }

    @Override
    public SendResult send(String message) {
        System.out.println("[SMS] " + message);
        return new SendResult(type(), true, "Success send.");
    }
}
