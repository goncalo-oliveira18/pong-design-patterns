package Pong.model.elements;

import com.googlecode.lanterna.TextColor;

public class PowerBoxPaddleModel extends PowerBoxModel<PaddleModel> {
    public PowerBoxPaddleModel(int x, int y, int width, int height, PowerStrategy<PaddleModel> strategy){
        super(x, y, width, height, strategy);
    }
    @Override
    public void applyPower(PaddleModel paddle){
        strategy.applyPower(paddle);
    }

    @Override
    public TextColor getColor() {
        return TextColor.Factory.fromString("#8A2BE2");
    }


}

