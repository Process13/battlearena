package game_classes;

public interface GameClassAttributes {
    int[] getDamageRange();

    int specialAbility(GameClass opponent);

    int getMaxHealthPoints();
}
