package Pong.model.elements.creator;
import Pong.MyRandom;
import Pong.model.creator.elements.power.PowerBoxBallCreator;
import Pong.model.elements.power.PowerBoxBallModel;
import Pong.model.elements.power.ReflectionPower;
import Pong.model.elements.power.SpeedPower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PowerBoxCreatorTest {
    private List<PowerBoxBallModel> powerBoxList;
    @BeforeEach
    public void setUp(){
        powerBoxList = new ArrayList<PowerBoxBallModel>();
    }

    @Test
    public void createPowerBoxModelSpeed() {
        class MyRandomStub extends MyRandom{
            @Override
            public int nextInt(){
                return 1;
            }
        }
        PowerBoxBallCreator powerBoxCreator = new PowerBoxBallCreator(new MyRandomStub());
        powerBoxCreator.create(powerBoxList);
        assertEquals(powerBoxList.size(), 1);
        PowerBoxBallModel powerBoxModel = powerBoxList.get(0);
        assertEquals(1, powerBoxModel.getPosition().getX());
        assertEquals(1, powerBoxModel.getPosition().getY());
        assert(powerBoxModel.getPowerStrategy() instanceof SpeedPower);
    }

    @Test
    public void createPowerBoxModelReflection() {
        class MyRandomStub extends MyRandom{
            @Override
            public int nextInt(){
                return 0;
            }
        }
        PowerBoxBallCreator powerBoxCreator = new PowerBoxBallCreator(new MyRandomStub());
        powerBoxCreator.create(powerBoxList);
        assertEquals(powerBoxList.size(), 1);
        PowerBoxBallModel powerBoxModel = powerBoxList.get(0);
        assertEquals(0, powerBoxModel.getPosition().getX());
        assertEquals(0, powerBoxModel.getPosition().getY());
        assert(powerBoxModel.getPowerStrategy() instanceof ReflectionPower);
    }
}