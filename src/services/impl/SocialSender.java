package services.impl;

import domain.ChannelType;
import domain.SendResult;
import services.ChannelSender;

public class SocialSender implements ChannelSender {

    @Override
    public ChannelType type() {
        return ChannelType.SOCIAL;
    }

    @Override
    public SendResult send(String message) {
        String post = message.length() > 60 ? message.substring(0, 60) : message;
        System.out.println("[SOCIAL] " + post);
        return new SendResult(type(), true, "Success post.");
    }
}
