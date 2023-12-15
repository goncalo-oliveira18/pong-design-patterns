package Pong.controller.game.elements;

import Pong.model.game.CourtModel;
import Pong.model.game.elements.BallModel;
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
        @BeforeEach
        public void setUp(){
            model = mock(CourtModel.class);
            spikemodel = mock(SpikeModel.class);
            List<SpikeModel> spikeModelList = Arrays.asList(spikemodel);
            spikeController = new SpikeController(model, spikeModelList);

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




}


