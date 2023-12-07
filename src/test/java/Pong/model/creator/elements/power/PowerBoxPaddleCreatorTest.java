package Pong.model.creator.elements.power;

import Pong.MyRandom;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.power.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PowerBoxPaddleCreatorTest {
    private List<PowerBoxPaddleModel> powerBoxPaddleList;
    private MyRandom random1;
    private MyRandom random2;
    private MyRandom random3;
    @BeforeEach
    public void setUp(){
        powerBoxPaddleList=new ArrayList<PowerBoxPaddleModel>();
        random1=mock(MyRandom.class);
        random2=mock(MyRandom.class);
        random3=mock(MyRandom.class);
    }
    @Test
    public void createTest(){
        when(random1.nextInt(0, CourtModel.getCourtWidth())).thenReturn(40);
        when(random1.nextInt(0, CourtModel.getCourtHeight())).thenReturn(30);
        PowerBoxPaddleCreator powerBoxPaddleCreator = new PowerBoxPaddleCreator(random1);
        powerBoxPaddleCreator.create(powerBoxPaddleList);
        for(PowerBoxPaddleModel powerBox : powerBoxPaddleList){
            assert(powerBox.getPosition().getX() >= 15 && powerBox.getPosition().getX() <= CourtModel.getCourtWidth() - 15);
            assert(powerBox.getPosition().getY() >= 5 && powerBox.getPosition().getY() <= CourtModel.getCourtHeight() - 5);
        }
        assertEquals(3,powerBoxPaddleList.size());


        powerBoxPaddleList.clear();
        when(random2.nextInt(0, CourtModel.getCourtWidth())).thenReturn(7);
        when(random2.nextInt(0, CourtModel.getCourtHeight())).thenReturn(25);
        powerBoxPaddleCreator = new PowerBoxPaddleCreator(random2);
        powerBoxPaddleCreator.create(powerBoxPaddleList);
        for(PowerBoxPaddleModel powerBox : powerBoxPaddleList){
            assert(powerBox.getPosition().getX() >= 15 && powerBox.getPosition().getX() <= CourtModel.getCourtWidth() - 15);
            assert(powerBox.getPosition().getY() >= 5 && powerBox.getPosition().getY() <= CourtModel.getCourtHeight() - 5);
        }
        assertEquals(0,powerBoxPaddleList.size());


        powerBoxPaddleList.clear();
        when(random3.nextInt(0, CourtModel.getCourtWidth())).thenReturn(70);
        when(random3.nextInt(0, CourtModel.getCourtHeight())).thenReturn(4);
        powerBoxPaddleCreator = new PowerBoxPaddleCreator(random3);
        powerBoxPaddleCreator.create(powerBoxPaddleList);
        for(PowerBoxPaddleModel powerBox : powerBoxPaddleList){
            assert(powerBox.getPosition().getX() >= 15 && powerBox.getPosition().getX() <= CourtModel.getCourtWidth() - 15);
            assert(powerBox.getPosition().getY() >= 5 && powerBox.getPosition().getY() <= CourtModel.getCourtHeight() - 5);
        }
        assertEquals(0,powerBoxPaddleList.size());
    }
    @Test
    public void createPowerBoxModelEnlargeTest(){
        class MyRandomStub extends MyRandom{
            @Override
            public int nextInt(int min, int max){
                if(min == 0 && max == CourtModel.getCourtWidth()) return 19;
                else if(min == 0 && max == CourtModel.getCourtHeight()) return 16;
                else return 1;
            }
        }
        PowerBoxPaddleCreator powerBoxCreator = new PowerBoxPaddleCreator(new MyRandomStub());
        powerBoxCreator.create(powerBoxPaddleList);
        assertEquals(powerBoxPaddleList.size(), 3);
        PowerBoxPaddleModel powerBoxModel = powerBoxPaddleList.get(0);
        assertEquals(19, powerBoxModel.getPosition().getX());
        assertEquals(16, powerBoxModel.getPosition().getY());
        assert(powerBoxModel.getPowerStrategy() instanceof EnlargePower);

    }
    @Test
    public void createPowerBoxModelInvertTest(){
            class MyRandomStub extends MyRandom{
                @Override
                public int nextInt(int min, int max){
                    if(min == 0 && max == CourtModel.getCourtWidth()) return 43;
                    else if(min == 0 && max == CourtModel.getCourtHeight()) return 19;
                    else return 0;
                }
            }
            PowerBoxPaddleCreator powerBoxCreator = new PowerBoxPaddleCreator(new MyRandomStub());
            powerBoxCreator.create(powerBoxPaddleList);
            assertEquals(powerBoxPaddleList.size(), 3);
            PowerBoxPaddleModel powerBoxModel = powerBoxPaddleList.get(0);
            assertEquals(43, powerBoxModel.getPosition().getX());
            assertEquals(19, powerBoxModel.getPosition().getY());
            assert(powerBoxModel.getPowerStrategy() instanceof InvertPower);
    }
}
