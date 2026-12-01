package game_classes;

public enum GameClassType {
    WARRIOR("Warrior"),
    MAGE("Mage"),
    ROGUE("Rogue");

    private final String name;

    GameClassType(String name) {
        this.name = name;
    }

    public String getClassName() {
        return name;
    }

}