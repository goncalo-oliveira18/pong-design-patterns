package Pong.model.game.elements;

import java.util.Random;

public class BallModel extends AutoYMovableElement {
    private int x_direction;
    public BallModel(int x, int y, int width, int height){
        super(x, y, width, height);
        Random random = new Random();
        x_direction = random.nextBoolean() ? 1 : -1;
    }

    public BallModel(int x, int y, int diameter) {
        super(x, y, diameter, diameter);
        Random random = new Random();
        x_direction = random.nextBoolean() ? 1 : -1;
    }

    public void setXDirection(int x_direction){
        this.x_direction = x_direction;
    }
    public int getXDirection(){return x_direction;}
    @Override
    public Position move(){
        return new Position(position.getX() + x_direction * speed, position.getY() + y_direction * speed);
    }


}
