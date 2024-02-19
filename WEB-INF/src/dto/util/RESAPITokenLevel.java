package dto.util;

public enum RESAPITokenLevel {
    LEVEL_1(true, false, false),
    LEVEL_2(true, true, false),
    LEVEL_3(true, true, true);

    private boolean postAuthorized;
    private boolean getAuthorized;
    private boolean alterAuthorized;

    private RESAPITokenLevel(boolean getAuthorized, boolean postAuthorized, boolean alterAuthorized) {
        this.getAuthorized = getAuthorized;
        this.postAuthorized = postAuthorized;
        this.alterAuthorized = alterAuthorized;
    }

    public boolean isGetAuthorized() {
        return getAuthorized;
    }

    public boolean isPostAuthorized() {
        return postAuthorized;
    }

    public boolean isAlterAuthorized() {
        return alterAuthorized;
    }

}
