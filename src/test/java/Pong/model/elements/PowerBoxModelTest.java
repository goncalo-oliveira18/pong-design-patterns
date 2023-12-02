package Pong.model.elements;

import Pong.model.elements.BallModel;
import Pong.model.elements.ReflectionPower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import org.mockito.Mockito;
public class PowerBoxModelTest {

    PowerBoxModel powerBox;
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
