package Pong.model.game.elements.power;

import Pong.model.game.elements.BallModel;
import com.googlecode.lanterna.TextColor;

public class PowerBoxBallModel extends PowerBoxModel<BallModel> {
    public PowerBoxBallModel(int x, int y, int width, int height, PowerStrategy<BallModel> strategy){
        super(x, y, width, height, strategy);
    }
    @Override
    public void applyPower(BallModel ball){
        strategy.applyPower(ball);
    }

    @Override
    public TextColor getColor() {
        return TextColor.Factory.fromString("#CCCC00");
    }


}

