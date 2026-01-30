package services.impl;

import domain.ChannelType;
import domain.SendResult;
import services.ChannelSender;

public class WhatsAppSender implements ChannelSender {

    @Override
    public ChannelType type() {
        return ChannelType.WHATSAPP;
    }

    @Override
    public SendResult send(String message) {
        System.out.println("[WHATSAPP] " + message);
        return new SendResult(type(), true, "Success send.");
    }
}
