package Pong;

import java.util.Random;

public class MyRandom{
    private final Random random;
    public MyRandom(){
        random = new Random();
    }
    public int nextInt(){
        return random.nextInt();
    }

    public int nextInt(int range) {
        return random.nextInt(range);
    }
}