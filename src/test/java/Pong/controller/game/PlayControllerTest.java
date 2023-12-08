package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.game.CourtModel;
import Pong.model.game.PlayModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class PlayControllerTest {
    private GUI gui;
    private PlayModel playModel;
    private CourtModel courtModel;
    private PlayController playController;
    @BeforeEach
    public void setUp(){
        gui = mock(GUI.class);
        playModel = mock(PlayModel.class);
        courtModel = mock(CourtModel.class);
        when(playModel.getCourtModel()).thenReturn(courtModel);
        playController = new PlayController(playModel, gui);
    }

    @Test
    public void getCourtControllerTest(){
        assertEquals(playController.courtController, playController.getCourtController());
    }

    @Test
    public void getScoreBoardControllerTest(){
        assertEquals(playController.scoreBoardController, playController.getScoreBoardController());
    }
    @Test
    public void executeTestNoRestart(){
        reset(playModel);
        Game game = mock(Game.class);
        CourtController courtController = mock(CourtController.class);
        ScoreBoardController scoreBoardController = mock(ScoreBoardController.class);
        CollisionDetector collisionDetector = mock(CollisionDetector.class);
        playController.collisionDetector = collisionDetector;
        playController.scoreBoardController = scoreBoardController;
        playController.courtController = courtController;
        when(playModel.getRestartedFlag()).thenReturn(false);

        playController.execute(game, gui);
        verify(playModel, times(1)).getRestartedFlag();
        verify(collisionDetector, times(1)).checkBallCollisions();
        verify(courtController, times(1)).execute(game, gui);
        verify(scoreBoardController, times(1)).execute(game, gui);
        verifyNoMoreInteractions(playModel, courtController, scoreBoardController, collisionDetector);

   }
   @Test
    public void executeTestRestart(){
        reset(playModel);
       PlayController playControllerSpy = spy(playController);
       Game game = mock(Game.class);
       CourtController courtController = mock(CourtController.class);
       ScoreBoardController scoreBoardController = mock(ScoreBoardController.class);
       CollisionDetector collisionDetector = mock(CollisionDetector.class);
       playControllerSpy.collisionDetector = collisionDetector;
       playControllerSpy.scoreBoardController = scoreBoardController;
       playControllerSpy.courtController = courtController;
       when(playModel.getRestartedFlag()).thenReturn(true);
       doNothing().when(playControllerSpy).createControllers();
       playControllerSpy.execute(game, gui);

        doNothing().when(playControllerSpy).createControllers();
        verify(playModel, times(1)).getRestartedFlag();
        verify(playModel, times(1)).setRestartedFlagFalse();
        verify(collisionDetector, times(1)).checkBallCollisions();
        verify(courtController, times(1)).execute(game, gui);
        verify(scoreBoardController, times(1)).execute(game, gui);
        verifyNoMoreInteractions(playModel, courtController, scoreBoardController, collisionDetector);
   }
}
