package services.impl;

import domain.ChannelType;
import domain.SendResult;
import services.ChannelSender;

public class EmailSender implements ChannelSender {

    @Override
    public ChannelType type() {
        return ChannelType.EMAIL;
    }

    @Override
    public SendResult send(String message) {
        System.out.println("[EMAIL] " + message);
        return new SendResult(type(), true, "Success send.");
    }
}