package Pong.model.creator;

import Pong.model.elements.BallModel;

public class BallCreator extends ElementCreator<BallModel> {
    @Override
    public BallModel create(int x, int y, int width, int height) {
        return new BallModel(x, y, width, height);
    }
}
