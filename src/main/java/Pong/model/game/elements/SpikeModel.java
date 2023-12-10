package Pong.model.game.elements;

import java.util.Random;

public class SpikeModel extends AutoYMovableElement {

    public SpikeModel(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    @Override
    public Position move() {
        return new Position(position.getX(), position.getY() + y_direction * speed);
    }

}
