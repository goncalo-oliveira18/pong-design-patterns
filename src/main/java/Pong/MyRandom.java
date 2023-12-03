package Pong;

import java.util.Random;

public class MyRandom{
    private final Random random;
    public MyRandom(){
        random = new Random();
    }
    public int nextInt(int min, int max){
        return random.nextInt(max - min) + min;
    }


}