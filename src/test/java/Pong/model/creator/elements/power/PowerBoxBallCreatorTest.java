package Pong.model.creator.elements.power;
import Pong.MyRandom;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.power.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class PowerBoxBallCreatorTest {
    private List<PowerBoxBallModel> powerBoxBallList;

    private MyRandom random1;
    private MyRandom random2;
    private MyRandom random3;

    @BeforeEach
    public void setUp(){
        powerBoxBallList = new ArrayList<PowerBoxBallModel>();
        random1=mock(MyRandom.class);
        random2=mock(MyRandom.class);
        random3=mock(MyRandom.class);

    }

    @Test
    public void createTest(){
        when(random1.nextInt(0, CourtModel.getCourtWidth())).thenReturn(40);
        when(random1.nextInt(0, CourtModel.getCourtHeight())).thenReturn(30);
        PowerBoxBallCreator powerBoxBallCreator = new PowerBoxBallCreator(random1);
        powerBoxBallCreator.create(powerBoxBallList);
        for(PowerBoxBallModel powerBox : powerBoxBallList){
            assert(powerBox.getPosition().getX() >= 15 && powerBox.getPosition().getX() <= CourtModel.getCourtWidth() - 15);
            assert(powerBox.getPosition().getY() >= 5 && powerBox.getPosition().getY() <= CourtModel.getCourtHeight() - 5);
        }
        assertEquals(3,powerBoxBallList.size());


        powerBoxBallList.clear();
        when(random2.nextInt(0, CourtModel.getCourtWidth())).thenReturn(7);
        when(random2.nextInt(0, CourtModel.getCourtHeight())).thenReturn(30);
        powerBoxBallCreator = new PowerBoxBallCreator(random2);
        powerBoxBallCreator.create(powerBoxBallList);
        for(PowerBoxBallModel powerBox : powerBoxBallList){
            assert(powerBox.getPosition().getX() >= 15 && powerBox.getPosition().getX() <= CourtModel.getCourtWidth() - 15);
            assert(powerBox.getPosition().getY() >= 5 && powerBox.getPosition().getY() <= CourtModel.getCourtHeight() - 5);
        }
        assertEquals(0,powerBoxBallList.size());


        powerBoxBallList.clear();
        when(random3.nextInt(0, CourtModel.getCourtWidth())).thenReturn(40);
        when(random3.nextInt(0, CourtModel.getCourtHeight())).thenReturn(3);
        powerBoxBallCreator = new PowerBoxBallCreator(random3);
        powerBoxBallCreator.create(powerBoxBallList);
        for(PowerBoxBallModel powerBox : powerBoxBallList){
            assert(powerBox.getPosition().getX() >= 15 && powerBox.getPosition().getX() <= CourtModel.getCourtWidth() - 15);
            assert(powerBox.getPosition().getY() >= 5 && powerBox.getPosition().getY() <= CourtModel.getCourtHeight() - 5);
        }
        assertEquals(0,powerBoxBallList.size());
    }
    @Test
    public void createPowerBoxModelSpeedTest() {
        class MyRandomStub extends MyRandom{
            @Override
            public int nextInt(int min, int max){
                if(min == 0 && max == CourtModel.getCourtWidth()) return 20;
                else if(min == 0 && max == CourtModel.getCourtHeight()) return 18;
                else return 1;
            }
        }
        PowerBoxBallCreator powerBoxCreator = new PowerBoxBallCreator(new MyRandomStub());
        powerBoxCreator.create(powerBoxBallList);
        assertEquals(3, powerBoxBallList.size());
        PowerBoxBallModel powerBoxModel = powerBoxBallList.get(0);
        assertEquals(20, powerBoxModel.getPosition().getX());
        assertEquals(18, powerBoxModel.getPosition().getY());
        assert(powerBoxModel.getPowerStrategy() instanceof SpeedPower);
    }

    @Test
    public void createPowerBoxModelReflectionTest() {
        class MyRandomStub extends MyRandom{
            @Override
            public int nextInt(int min, int max){
                if(min == 0 && max == CourtModel.getCourtWidth()) return 19;
                else if(min == 0 && max == CourtModel.getCourtHeight()) return 16;
                else return 0;
            }
        }
        PowerBoxBallCreator powerBoxCreator = new PowerBoxBallCreator(new MyRandomStub());
        powerBoxCreator.create(powerBoxBallList);
        assertEquals(powerBoxBallList.size(), 3);
        PowerBoxBallModel powerBoxModel = powerBoxBallList.get(0);
        assertEquals(19, powerBoxModel.getPosition().getX());
        assertEquals(16, powerBoxModel.getPosition().getY());
        assert(powerBoxModel.getPowerStrategy() instanceof ReflectionPower);
    }
    @Test
    public void createPowerBoxModelTeleportTest(){

        class MyRandomStub extends MyRandom{
            @Override
            public int nextInt(int min, int max){
                if(min == 0 && max == CourtModel.getCourtWidth()) return 17;
                else if(min == 0 && max == CourtModel.getCourtHeight()) return 15;
                else return 2;
            }
        }
        PowerBoxBallCreator powerBoxCreator = new PowerBoxBallCreator(new MyRandomStub());
        powerBoxCreator.create(powerBoxBallList);
        assertEquals(powerBoxBallList.size(), 3);
        PowerBoxBallModel powerBoxModel = powerBoxBallList.get(0);
        assertEquals(17, powerBoxModel.getPosition().getX());
        assertEquals(15, powerBoxModel.getPosition().getY());
        assert(powerBoxModel.getPowerStrategy() instanceof TeleportPower);
    }
}