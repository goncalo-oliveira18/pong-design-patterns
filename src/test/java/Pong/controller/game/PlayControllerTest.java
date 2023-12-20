package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.command.Command;
import Pong.model.game.CourtModel;
import Pong.model.game.PlayModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PlayControllerTest {
    private GUI gui;
    private PlayModel playModel;
    private CourtModel courtModel;
    private PlayController playController;
    private Command command1;
    private Command command2;
    private Command command3;
    @BeforeEach
    public void setUp(){
        gui = mock(GUI.class);
        playModel = mock(PlayModel.class);
        courtModel = mock(CourtModel.class);
        when(playModel.getCourtModel()).thenReturn(courtModel);
        playController = new PlayController(playModel, gui);
        command1 = mock(Command.class);
        command2 = mock(Command.class);
        command3 = mock(Command.class);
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

    @Test
    public void executeCommandsNoExceptionTest() throws IOException, FontFormatException {
        playController.commandList.add(command1);
        playController.commandList.add(command2);
        playController.commandList.add(command3);
        try{
           playController.executeCommands();
        }catch (RuntimeException e){
            fail();
        }
        verify(command1, times(1)).execute();
        verify(command2, times(1)).execute();
        verify(command3, times(1)).execute();
        verifyNoMoreInteractions(command1, command2, command3);
    }
    @Test
    public void executeCommandsIOExceptionTest() throws IOException, FontFormatException {
        playController.commandList.add(command1);
        playController.commandList.add(command2);
        playController.commandList.add(command3);
        boolean exceptionThrown = false;
        doThrow(IOException.class).when(command3).execute();
        try{
            playController.executeCommands();
        }catch (RuntimeException e){
            exceptionThrown = true;
        }
        verify(command1, times(1)).execute();
        verify(command2, times(1)).execute();
        verify(command3, times(1)).execute();
        verifyNoMoreInteractions(command1, command2, command3);
        assertTrue(exceptionThrown);
    }
    @Test
    public void executeTestFontFormatException() throws IOException, FontFormatException {

        playController.commandList.add(command1);
        playController.commandList.add(command2);
        playController.commandList.add(command3); boolean exceptionThrown = false;
        doThrow(FontFormatException.class).when(command3).execute();
        try {
            playController.executeCommands();
        } catch (RuntimeException e) {
            exceptionThrown = true;
        }
        verify(command1, times(1)).execute();
        verify(command2, times(1)).execute();
        verify(command3, times(1)).execute();
        verifyNoMoreInteractions(command1, command2, command3);
        assertTrue(exceptionThrown);
    }

    @Test
    public void addCommandTest(){
        assertTrue(playController.commandList.isEmpty());
        playController.addCommand(command1);
        assertEquals(1, playController.commandList.size());
        assertEquals(command1, playController.commandList.get(0));
        playController.addCommand(command2);
        assertEquals(2, playController.commandList.size());
        assertEquals(command1, playController.commandList.get(0));
        assertEquals(command2, playController.commandList.get(1));
    }

}
