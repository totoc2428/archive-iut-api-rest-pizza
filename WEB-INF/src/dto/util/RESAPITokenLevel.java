package dto.util;

public enum RESAPITokenLevel {
    LEVEL_1(true, false, false, false),
    LEVEL_2(true, true, false, false),
    LEVEL_3(true, true, true, false),
    LEVEL_4(true, true, true, true);

    private boolean postAuthorized;
    private boolean getAuthorized;
    private boolean deleteAuthorized;
    private boolean alterAuthorized;
    private boolean patchAuthorized;

    private RESAPITokenLevel(boolean getAuthorized, boolean postAuthorized, boolean deleteAuthorized,
            boolean alterAuthorized) {
        this.getAuthorized = getAuthorized;
        this.postAuthorized = postAuthorized;
        this.deleteAuthorized = deleteAuthorized;
        this.alterAuthorized = alterAuthorized;
        this.patchAuthorized = alterAuthorized;
    }

    public boolean isGetAuthorized() {
        return getAuthorized;
    }

    public boolean isPostAuthorized() {
        return postAuthorized;
    }

    public boolean isDeleteAuthorized() {
        return deleteAuthorized;
    }

    public boolean isAlterAuthorized() {
        return alterAuthorized;
    }

    public boolean isPatchAuthorized() {
        return patchAuthorized;
    }
}
