package Pong.model.elements.creator;
import Pong.MyRandom;
import Pong.model.creator.PowerBoxCreator;
import Pong.model.elements.PowerBoxModel;
import Pong.model.elements.PowerStrategy;
import Pong.model.elements.ReflectionPower;
import Pong.model.elements.SpeedPower;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PowerBoxCreatorTest {

    @Test
    public void createPowerBoxModelSpeed() {
        class MyRandomStub extends MyRandom{
            @Override
            public int nextInt(){
                return 1;
            }
        }
        PowerBoxCreator powerBoxCreator = new PowerBoxCreator(new MyRandomStub());
        PowerBoxModel powerBoxModel = powerBoxCreator.create(1, 2, 3, 4);
        assertNotNull(powerBoxModel);
        assertEquals(1, powerBoxModel.getPosition().getX());
        assertEquals(2, powerBoxModel.getPosition().getY());
        assertEquals(3, powerBoxModel.getWidth());
        assertEquals(4, powerBoxModel.getHeight());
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
        PowerBoxCreator powerBoxCreator = new PowerBoxCreator(new MyRandomStub());
        PowerBoxModel powerBoxModel = powerBoxCreator.create(2, 3, 4, 5);
        assertNotNull(powerBoxModel);
        assertEquals(2, powerBoxModel.getPosition().getX());
        assertEquals(3, powerBoxModel.getPosition().getY());
        assertEquals(4, powerBoxModel.getWidth());
        assertEquals(5, powerBoxModel.getHeight());
        assert(powerBoxModel.getPowerStrategy() instanceof ReflectionPower);
    }
}