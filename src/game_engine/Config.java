package game_engine;

public enum Config {
    /// ammount = ammount/DEFENDING_DAMAGE_REDUCTION
    DEFENDING_DAMAGE_REDUCTION(3),
    /// Turns that defending lasts
    DEFENDING_TURNS_ACTIVE(2),
    /// Ammount healed by healing
    HEAL_AMOUNT(25),
    /// Turns until ability becomes available after use
    ABILITY_COOLDOWN_ROUNDS(4),
    PORT_NUMBER(8080);

    private final int number;

    Config(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }
}
