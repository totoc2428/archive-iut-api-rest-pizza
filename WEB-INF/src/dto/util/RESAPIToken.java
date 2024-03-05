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

    public static RESAPIToken generate(RESAPITokenLevel resapiTokenLevel, ArrayList<RESAPIToken> tokens) {

        String id = HashGenerator.generateRandomHash();
        RESAPIToken resapiToken = new RESAPIToken(resapiTokenLevel, id);
        while (tokens.contains(resapiToken)) {
            id = HashGenerator.generateRandomHash();
            resapiToken = new RESAPIToken(resapiTokenLevel, id);
        }

        return resapiToken;
    }

    @Override
    public String toString() {
        return "RESAPIToken [level=" + level + ", id=" + id + "]";
    }

}
