package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.game.CourtController;
import Pong.controller.game.elements.ElementController;
import Pong.model.creator.factory.CourtRandomFactory;
import Pong.model.game.CourtModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class CourtControllerTest {
    private CourtController courtController;
    private CourtModel model;
    private ElementController elementController1;
    private ElementController elementController2;
    private ElementController elementController3;
    @BeforeEach
    public void setUp(){
        elementController1 = mock(ElementController.class);
        elementController2 = mock(ElementController.class);
        elementController3 = mock(ElementController.class);
        model = mock(CourtModel.class);
        courtController = new CourtController(model, Arrays.asList(elementController1, elementController2, elementController3));

    }
    @Test
    public void executeTest(){
        Game game = mock(Game.class);
        GUI gui = mock(GUI.class);
        courtController.execute(game, gui);
        verify(elementController1, times(1)).execute(game, gui);
        verify(elementController2, times(1)).execute(game, gui);
        verify(elementController3, times(1)).execute(game, gui);
        verifyNoMoreInteractions(elementController1, elementController2, elementController3);
    }

    @Test
    public void randomCourtFactoryTest(){
        CourtRandomFactory courtRandomFactory = mock(CourtRandomFactory.class);
        courtController.randomCourtFactory = courtRandomFactory;
        courtController.createRandomElements();
        verify(courtRandomFactory, times(1)).createElements();
        verifyNoMoreInteractions(courtRandomFactory);
    }



}
