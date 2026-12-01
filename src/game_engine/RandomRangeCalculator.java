package game_engine;

import java.util.Random;

public class RandomRangeCalculator {
    private final Random random = new Random();

    public int getRandomNumberFromRange(int minRange, int maxRange) {
        return random.nextInt(minRange, maxRange + 1);
    }
}
