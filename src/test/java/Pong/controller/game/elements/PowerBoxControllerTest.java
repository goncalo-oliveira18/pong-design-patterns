package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PowerBoxControllerTest {
    private PowerBoxController powerBoxController;
    private PowerBoxBallModel powerBox1;
    private PowerBoxBallModel powerBox2;
    private PowerBoxPaddleModel powerBox3;
    private PowerBoxPaddleModel powerBox4;
    private CourtModel model;
    private Game game;
    private GUI gui;
    private List<PowerBoxBallModel> powerBoxBallList;
    private  List<PowerBoxPaddleModel> powerBoxPaddleList;
    @BeforeEach
    public void setUp(){
        model = mock(CourtModel.class);
        powerBox1 = mock(PowerBoxBallModel.class);
        powerBox2 = mock(PowerBoxBallModel.class);
        powerBox3 = mock(PowerBoxPaddleModel.class);
        powerBox4 = mock(PowerBoxPaddleModel.class);
        powerBoxBallList = new ArrayList<>();
        powerBoxBallList.add(powerBox1);
        powerBoxBallList.add(powerBox2);
        when(model.getPowerBoxesBall()).thenReturn(powerBoxBallList);
        powerBoxPaddleList = new ArrayList<>();
        powerBoxPaddleList.add(powerBox3);
        powerBoxPaddleList.add(powerBox4);
        when(model.getPowerBoxesPaddle()).thenReturn(powerBoxPaddleList);
        powerBoxController = new PowerBoxController(model);
        game=mock(Game.class);
        gui=mock(GUI.class);
    }
    @Test
    public void addPowerBoxBallRemovalTest(){
        assertTrue(powerBoxController.powerBoxesBallToRemove.isEmpty());
        powerBoxController.addPowerBoxBallRemoval(powerBox1);
        assertEquals(1, powerBoxController.powerBoxesBallToRemove.size());
        assertEquals(powerBox1, powerBoxController.powerBoxesBallToRemove.get(0));
        powerBoxController.addPowerBoxBallRemoval(powerBox2);
        assertEquals(2, powerBoxController.powerBoxesBallToRemove.size());
        assertEquals(powerBox1, powerBoxController.powerBoxesBallToRemove.get(0));
        assertEquals(powerBox2, powerBoxController.powerBoxesBallToRemove.get(1));

    }

    @Test
    public void addPowerBoxPaddleRemovalTest(){
        assertTrue(powerBoxController.powerBoxesPaddleToRemove.isEmpty());
        powerBoxController.addPowerBoxPaddleRemoval(powerBox3);
        assertEquals(1, powerBoxController.powerBoxesPaddleToRemove.size());
        assertEquals(powerBox3, powerBoxController.powerBoxesPaddleToRemove.get(0));
        powerBoxController.addPowerBoxPaddleRemoval(powerBox4);
        assertEquals(2, powerBoxController.powerBoxesPaddleToRemove.size());
        assertEquals(powerBox3, powerBoxController.powerBoxesPaddleToRemove.get(0));
        assertEquals(powerBox4, powerBoxController.powerBoxesPaddleToRemove.get(1));

    }

    @Test
    public void executeTest(){
        assertEquals(2, powerBoxBallList.size());
        assertEquals(2, powerBoxPaddleList.size());
        powerBoxController.powerBoxesBallToRemove.add(powerBox1);
        powerBoxController.powerBoxesBallToRemove.add(powerBox2);
        powerBoxController.powerBoxesPaddleToRemove.add(powerBox3);
        powerBoxController.powerBoxesPaddleToRemove.add(powerBox4);
        powerBoxController.execute(game, gui);
        assertTrue(powerBoxController.powerBoxesBallToRemove.isEmpty());
        assertTrue(powerBoxController.powerBoxesPaddleToRemove.isEmpty());
        assertTrue(powerBoxBallList.isEmpty());
        assertTrue(powerBoxPaddleList.isEmpty());

    }
}
