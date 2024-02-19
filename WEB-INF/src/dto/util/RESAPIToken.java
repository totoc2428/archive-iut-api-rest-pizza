package dto.util;

public class RESAPIToken {
    private RESAPITokenLevel level;
    private String value;

    public RESAPIToken(RESAPITokenLevel level, String value) {
        this.level = level;
        this.value = value;
    }

    public RESAPIToken() {
    }

    public RESAPITokenLevel getlevel() {
        return level;
    }

    public String getValue() {
        return value;
    }

    public static RESAPIToken generate(int level) {
        return null;
    }
}
