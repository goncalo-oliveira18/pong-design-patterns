package Pong.model.elements.creator;

import Pong.model.creator.PowerStrategyCreator;
import Pong.model.elements.PowerStrategy;
import Pong.model.elements.ReflectionPower;
import Pong.model.elements.SpeedPower;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PowerStrategyCreatorTest {

    @Test
    public void createReflectionPower() {
        PowerStrategyCreator creator = new PowerStrategyCreator(0);
        PowerStrategy reflectionPower = creator.createReflectionPower();
        assertNotNull(reflectionPower);
        assertTrue(reflectionPower instanceof ReflectionPower);
    }

    @Test
    public void createSpeedPower() {
        PowerStrategyCreator creator = new PowerStrategyCreator(1);

        PowerStrategy speedPower = creator.createSpeedPower();

        assertNotNull(speedPower);
        assertTrue(speedPower instanceof SpeedPower);
    }

}
