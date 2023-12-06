package Pong.model.creator.elements.power;
import Pong.MyRandom;
import Pong.model.game.CourtModel;
import Pong.model.creator.elements.power.PowerBoxBallCreator;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import Pong.model.game.elements.power.ReflectionPower;
import Pong.model.game.elements.power.SpeedPower;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;

public class PowerBoxCreatorTest {
    private List<PowerBoxBallModel> powerBoxList;
    @BeforeEach
    public void setUp(){
        powerBoxList = new ArrayList<PowerBoxBallModel>();
    }

    @Test
    public void createTest(){
        List<PowerBoxPaddleModel> powerBoxPaddleModels = new ArrayList<>();
        PowerBoxPaddleCreator powerBoxPaddleCreator = new PowerBoxPaddleCreator(new MyRandom());
        for(PowerBoxPaddleModel powerBox : powerBoxPaddleModels){
            assert(powerBox.getPosition().getX() >= 15 && powerBox.getPosition().getX() < CourtModel.getCourtWidth() - 15);
            assert(powerBox.getPosition().getY() >= 5 && powerBox.getPosition().getX() < CourtModel.getCourtHeight() - 5);
        }

    }
    @Test
    public void createPowerBoxModelSpeed() {
        class MyRandomStub extends MyRandom{
            @Override
            public int nextInt(int min, int max){
                if(min == 0 && max == CourtModel.getCourtWidth()) return 20;
                else if(min == 0 && max == CourtModel.getCourtHeight()) return 18;
                else return 1;
            }
        }
        PowerBoxBallCreator powerBoxCreator = new PowerBoxBallCreator(new MyRandomStub());
        powerBoxCreator.create(powerBoxList);
       assertEquals(3, powerBoxList.size());
       PowerBoxBallModel powerBoxModel = powerBoxList.get(0);
        assertEquals(20, powerBoxModel.getPosition().getX());
        assertEquals(18, powerBoxModel.getPosition().getY());
        assert(powerBoxModel.getPowerStrategy() instanceof SpeedPower);
    }

    @Test
    public void createPowerBoxModelReflection() {
        class MyRandomStub extends MyRandom{
            @Override
            public int nextInt(int min, int max){
                if(min == 0 && max == CourtModel.getCourtWidth()) return 19;
                else if(min == 0 && max == CourtModel.getCourtHeight()) return 16;
                else return 0;
            }
        }
        PowerBoxBallCreator powerBoxCreator = new PowerBoxBallCreator(new MyRandomStub());
        powerBoxCreator.create(powerBoxList);
        assertEquals(powerBoxList.size(), 3);
        PowerBoxBallModel powerBoxModel = powerBoxList.get(0);
        assertEquals(19, powerBoxModel.getPosition().getX());
        assertEquals(16, powerBoxModel.getPosition().getY());
        assert(powerBoxModel.getPowerStrategy() instanceof ReflectionPower);
    }
}