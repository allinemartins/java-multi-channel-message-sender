package services;

import domain.ChannelType;
import domain.SendResult;

public interface ChannelSender {
    ChannelType type();
    SendResult send(String message);
}
