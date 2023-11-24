package Pong.model.creator;

import Pong.model.elements.PaddleModel;

public class PaddleCreator extends ElementCreator<PaddleModel> {
    @Override
    public PaddleModel create(int x, int y, int width, int height) {
        return new PaddleModel(x, y, width, height);
    }
}
