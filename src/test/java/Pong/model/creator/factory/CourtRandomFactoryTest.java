package Pong.model.creator.factory;

import Pong.model.creator.elements.power.PowerBoxBallCreator;
import Pong.model.creator.elements.power.PowerBoxPaddleCreator;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

public class CourtRandomFactoryTest {
    private CourtRandomFactory courtRandomFactory;
    private List<PowerBoxBallModel> powerBoxBallList;
    private List<PowerBoxPaddleModel> powerBoxPaddleList;
    private PowerBoxBallModel powerBoxBall1;
    private PowerBoxBallModel powerBoxBall2;
    private PowerBoxPaddleModel powerBoxPaddle1;
    private PowerBoxPaddleModel powerBoxPaddle2;
    private PowerBoxPaddleModel powerBoxPaddle3;


    private CourtModel courtModel;
    @BeforeEach
    public void setUp(){
        courtModel = mock(CourtModel.class);
        powerBoxBall1 = mock(PowerBoxBallModel.class);
        powerBoxBall2 = mock(PowerBoxBallModel.class);
        powerBoxPaddle1 = mock(PowerBoxPaddleModel.class);
        powerBoxPaddle2 = mock(PowerBoxPaddleModel.class);
        powerBoxPaddle3 = mock(PowerBoxPaddleModel.class);
        courtRandomFactory = new CourtRandomFactory(courtModel);
        powerBoxBallList = new ArrayList<>(Arrays.asList(powerBoxBall1, powerBoxBall2));
        powerBoxPaddleList = new ArrayList<>(Arrays.asList(powerBoxPaddle1, powerBoxPaddle2));
    }

    @Test
    public void isAvailableTestTrue(){
        PowerBoxModel<?> powerBox = mock(PowerBoxModel.class);
        courtRandomFactory.isAvailable(powerBox, powerBoxBallList, powerBoxPaddleList);
        when(powerBox.collision(powerBoxBall1)).thenReturn(false);
        when(powerBox.collision(powerBoxBall2)).thenReturn(false);
        when(powerBox.collision(powerBoxPaddle1)).thenReturn(false);
        when(powerBox.collision(powerBoxPaddle2)).thenReturn(false);
        verify(powerBox, times(1)).collision(powerBoxBall1);
        verify(powerBox, times(1)).collision(powerBoxBall2);
        verify(powerBox, times(1)).collision(powerBoxPaddle1);
        verify(powerBox, times(1)).collision(powerBoxPaddle2);
        boolean result = courtRandomFactory.isAvailable(powerBox, powerBoxBallList, powerBoxPaddleList);
        assert result;
    }
    @Test
    public void isAvailableTestFalseFull(){
       powerBoxPaddleList.add(powerBoxPaddle3);
        PowerBoxModel<?> powerBox = mock(PowerBoxModel.class);

        when(powerBox.collision(powerBoxBall1)).thenReturn(false);
        when(powerBox.collision(powerBoxBall2)).thenReturn(false);
        when(powerBox.collision(powerBoxPaddle1)).thenReturn(false);
        when(powerBox.collision(powerBoxPaddle2)).thenReturn(false);
        when(powerBox.collision(powerBoxPaddle3)).thenReturn(false);

        courtRandomFactory.isAvailable(powerBox, powerBoxBallList, powerBoxPaddleList);
        
        verify(powerBox, times(0)).collision(powerBoxBall1);
        verify(powerBox, times(0)).collision(powerBoxBall2);
        verify(powerBox, times(0)).collision(powerBoxPaddle1);
        verify(powerBox, times(0)).collision(powerBoxPaddle2);
        verify(powerBox, times(0)).collision(powerBoxPaddle3);
        boolean result = courtRandomFactory.isAvailable(powerBox, powerBoxBallList, powerBoxPaddleList);
        assert !result;
    }

    @Test
    public void isAvailableTestFalse(){
        PowerBoxModel<?> powerBox = mock(PowerBoxModel.class);
        when(powerBox.collision(powerBoxBall1)).thenReturn(false);
        when(powerBox.collision(powerBoxBall2)).thenReturn(true);
        when(powerBox.collision(powerBoxPaddle1)).thenReturn(true);
        when(powerBox.collision(powerBoxPaddle2)).thenReturn(false);
        courtRandomFactory.isAvailable(powerBox, powerBoxBallList, powerBoxPaddleList);

        reset(powerBoxBall1, powerBoxBall2, powerBoxPaddle1, powerBoxPaddle2);
        verify(powerBox, times(1)).collision(powerBoxBall1);
        verify(powerBox, times(1)).collision(powerBoxBall2);
        verify(powerBox, times(0)).collision(powerBoxPaddle1);
        verify(powerBox, times(0)).collision(powerBoxPaddle2);
        boolean result = courtRandomFactory.isAvailable(powerBox, powerBoxBallList, powerBoxPaddleList);
        assert !result;
    }

    @Test
    public void createElementsTest(){
        CourtRandomFactory courtRandomFactorySpy = spy(courtRandomFactory);
        PowerBoxPaddleCreator powerBoxPaddleCreator = mock(PowerBoxPaddleCreator.class);
        doNothing().when(powerBoxPaddleCreator).create(anyList());
        courtRandomFactorySpy.powerBoxPaddleCreator = powerBoxPaddleCreator;
        PowerBoxBallCreator powerBoxBallCreator = mock(PowerBoxBallCreator.class);
        doNothing().when(powerBoxBallCreator).create(anyList());
        courtRandomFactorySpy.powerBoxBallCreator = powerBoxBallCreator;

        courtRandomFactorySpy.createElements();
        verify(courtRandomFactorySpy, times(1)).createElements();
        verify(powerBoxPaddleCreator, atMost(1)).create(anyList());
        verify(powerBoxBallCreator, atMost(1)).create(anyList());
    }
}
