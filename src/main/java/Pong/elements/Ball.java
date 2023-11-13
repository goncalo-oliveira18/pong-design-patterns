package Pong.elements;

import com.googlecode.lanterna.graphics.TextGraphics;

import java.util.Random;

public class Ball extends Element{
    Random random;
    int speed;

    public Ball(int x, int y, int width, int height) {
        super(x, y, width, height);
    }
    @Override
    public void draw(TextGraphics graphics) {
    }

}
