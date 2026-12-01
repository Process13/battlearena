package server_client;

public enum Command {
    SAVE,
    HISTORY,
    OK,
    ERROR,
    UNKNOWN;

    public static Command parse(String text) {
        if (text == null) {
            return UNKNOWN;
        }
        return switch (text.trim().toLowerCase()) {
            case "save" -> SAVE;
            case "history" -> HISTORY;
            case "ok" -> OK;
            case "error" -> ERROR;
            default -> UNKNOWN;
        };
    }
}
