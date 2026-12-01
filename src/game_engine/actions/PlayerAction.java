package game_engine.actions;

import game_classes.ActionType;
import game_classes.GameClass;
import game_engine.RandomRangeCalculator;
import user_interface.BattleInterface;

public class PlayerAction extends ComputerAction implements GameActions {
    private final RandomRangeCalculator damageCalculator = new RandomRangeCalculator();
    private final BattleInterface input;


    public PlayerAction(BattleInterface input) {
        this.input = input;
    }

    @Override
    public int useAttack(GameClass player, GameClass opponent) {
        int[] damageRange = player.getDamageRange();
        int damageDealt = damageCalculator.getRandomNumberFromRange(damageRange[0], damageRange[1]);
        return opponent.takeDamage(damageDealt, false);
    }

    @Override
    public int useSpecial(GameClass player, GameClass opponent) {
        player.setSpecialUsed(true);
        return player.specialAbility(opponent);
    }

    @Override
    public ActionType chooseAction(GameClass player, GameClass opponent) {
        boolean specialAvailable = !player.isSpecialUsed();
        int choice = input.readInt(1, specialAvailable ? 2 : 1);
        return choice == 1 ? ActionType.ATTACK : ActionType.SPECIAL;
    }
}
