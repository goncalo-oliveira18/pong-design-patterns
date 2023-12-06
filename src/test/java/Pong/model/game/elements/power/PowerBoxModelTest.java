package Pong.model.game.elements.power;

import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerStrategy;
import org.junit.jupiter.api.BeforeEach;

public class PowerBoxModelTest {

    PowerBoxBallModel powerBox;
    PowerStrategy powerStrategy;
    @BeforeEach
    public void setup(){
        class PowerStrategyStub implements PowerStrategy<BallModel>{
            public PowerStrategyStub(){}
            @Override
            public void applyPower(BallModel ball) {
                ball.setSpeed(5);
                ball.setXDirection(1);
                ball.setYDirection(1);
            }
        }
        powerStrategy = new PowerStrategyStub();
        //powerBox = new PowerBoxModel(powerStrategy);
    }
}
