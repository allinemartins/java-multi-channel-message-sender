package domain;

public class SendResult {
    private final ChannelType channel;
    private final boolean success;
    private final String details;

    public SendResult(ChannelType channel, boolean success, String details) {
        this.channel = channel;
        this.success = success;
        this.details = details;
    }

    public ChannelType getChannel() {
        return channel;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getDetails() {
        return details;
    }
}
