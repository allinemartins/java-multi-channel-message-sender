package services;

import domain.ChannelType;
import domain.InvalidMessageException;
import domain.SendResult;

import java.util.*;

public class MarketingDispatcher {

    private final Map<ChannelType, ChannelSender> senders;

    public MarketingDispatcher(List<ChannelSender> sendersList) {
        Map<ChannelType, ChannelSender> map = new EnumMap<>(ChannelType.class);
        for (ChannelSender s : sendersList) {
            map.put(s.type(), s);
        }
        this.senders = Collections.unmodifiableMap(map);
    }

    public List<SendResult> dispatch(String message, ChannelType target) {
        validate(message);

        if (target == ChannelType.EVERYTHING) {
            return dispatchToAll(message);
        }
        return dispatchToOne(message, target);
    }

    private List<SendResult> dispatchToAll(String message) {
        List<SendResult> results = new ArrayList<>();
        for (ChannelType t : ChannelType.values()) {
            if (t == ChannelType.EVERYTHING) continue;
            results.addAll(dispatchToOne(message, t));
        }
        return results;
    }

    private List<SendResult> dispatchToOne(String message, ChannelType target) {
        ChannelSender sender = senders.get(target);
        if (sender == null) {
            return List.of(new SendResult(target, false, "Channel doesn't supported."));
        }

        try {
            return List.of(sender.send(message));
        } catch (Exception e) {
            return List.of(new SendResult(target, false, "Fail to send: " + e.getMessage()));
        }
    }

    private void validate(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new InvalidMessageException("Invalid message: can't empty.");
        }
    }
}
