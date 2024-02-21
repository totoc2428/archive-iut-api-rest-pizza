package dto.util;

import java.util.ArrayList;

public class RESAPIToken {
    private RESAPITokenLevel level;
    private String id;

    public RESAPIToken(RESAPITokenLevel level, String id) {
        this.level = level;
        this.id = id;
    }

    public RESAPIToken() {
    }

    public RESAPITokenLevel getlevel() {
        return level;
    }

    public String getId() {
        return id;
    }

    public static RESAPIToken generate(int level, ArrayList<RESAPIToken> tokens) {
        RESAPITokenLevel resapiTokenLevel = level == 3 ? RESAPITokenLevel.LEVEL_3
                : level == 2 ? RESAPITokenLevel.LEVEL_2 : RESAPITokenLevel.LEVEL_1;

        String id = HashGenerator.generateRandomHash();
        RESAPIToken resapiToken = new RESAPIToken(resapiTokenLevel, id);
        while (tokens.contains(resapiToken)) {
            id = HashGenerator.generateRandomHash();
            resapiToken = new RESAPIToken(resapiTokenLevel, id);
        }

        return resapiToken;
    }
}
