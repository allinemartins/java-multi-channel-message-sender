package domain;

import java.util.Arrays;

public enum ChannelType {
    EMAIL(1, "Email"),
    SOCIAL(2, "Social"),
    WHATSAPP(3, "WhatsApp"),
    SMS(4, "SMS"),
    EVERYTHING(5, "Everything");

    private final int id;
    private final String label;

    ChannelType(int id, String label) {
        this.id = id;
        this.label = label;
    }

    public int id() {
        return id;
    }

    public String label() {
        return label;
    }

    public static ChannelType fromId(int id) {
        return Arrays.stream(values())
                .filter(c -> c.id == id)
                .findFirst()
                .orElse(EVERYTHING);
    }
}
