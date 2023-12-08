package Pong;

import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.api.constraints.Positive;

import static org.junit.jupiter.api.Assertions.*;

class MyRandomJqwik {

    @Property
    void nextIntShouldBeWithinRange(@ForAll @IntRange(min = 0, max = Integer.MAX_VALUE) int min, @ForAll @Positive int max) {
        Assume.that(min < max);
        MyRandom myRandom = new MyRandom();
        int result = myRandom.nextInt(min, max);
        assertTrue(result >= min && result < max);
    }
}