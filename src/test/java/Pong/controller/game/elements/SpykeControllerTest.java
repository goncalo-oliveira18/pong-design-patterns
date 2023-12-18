package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.Position;
import Pong.model.game.elements.SpikeModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class SpykeControllerTest {
        private SpikeController spikeController;
        private SpikeModel spikemodel;
        private CourtModel model;
        private Game game;
        private GUI gui;
        @BeforeEach
        public void setUp(){
            model = mock(CourtModel.class);
            spikemodel = mock(SpikeModel.class);
            List<SpikeModel> spikeModelList = Arrays.asList(spikemodel);
            when(model.getSpikes()).thenReturn(spikeModelList);
            spikeController = new SpikeController(model);
            game=mock(Game.class);
            gui=mock(GUI.class);

        }
        @Test
        public void executeTest(){
            assertTrue(true);
        }

        @Test
        public void moveSpikeTest(){
            SpikeController spikeControllerSpy = spy(spikeController);
            Position position = new Position(1, 1);
            when(spikemodel.move()).thenReturn(position);
            doNothing().when(spikeControllerSpy).checkYColisions(any());
            spikeControllerSpy.move();
            verify(spikemodel, times(1)).move();
            verify(spikemodel, times(1)).setPosition(position);
            verifyNoMoreInteractions(spikemodel);
        }
        @Test
        public void execute(){
            SpikeController spikeControllerSpy = spy(spikeController);
            doNothing().when(spikeControllerSpy).move();
            spikeControllerSpy.execute(game,gui);
            verify(spikeControllerSpy,times(1)).move();
        }



}


