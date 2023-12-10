package Pong.model.game.elements;

public class SpikeModel extends AutoYMovableModel {

    public SpikeModel(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    @Override
    public Position move() {
        return new Position(position.getX(), position.getY() + y_direction * speed);
    }

}
