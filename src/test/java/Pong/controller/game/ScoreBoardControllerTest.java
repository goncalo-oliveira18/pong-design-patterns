package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.command.Command;
import Pong.model.game.ScoreBoardModel;
import com.googlecode.lanterna.TerminalSize;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class ScoreBoardControllerTest {
    private Command command1;
    private Command command2;
    private Command command3;
    private ScoreBoardModel scoreBoardModel;
    private ScoreBoardController scoreBoardController;
    @BeforeEach
    public void setUp(){
        command1 = mock(Command.class);
        command2 = mock(Command.class);
        command3 = mock(Command.class);
        scoreBoardModel = mock(ScoreBoardModel.class);
        scoreBoardController = new ScoreBoardController(scoreBoardModel);
    }

    @Test
    public void addCommandTest(){
        assertTrue(scoreBoardController.commandList.isEmpty());
        scoreBoardController.addCommand(command1);
        assertEquals(1, scoreBoardController.commandList.size());
        assertEquals(command1, scoreBoardController.commandList.get(0));
        scoreBoardController.addCommand(command2);
        assertEquals(2, scoreBoardController.commandList.size());
        assertEquals(command2, scoreBoardController.commandList.get(1));
        scoreBoardController.addCommand(command3);
        assertEquals(3, scoreBoardController.commandList.size());
        assertEquals(command3, scoreBoardController.commandList.get(2));
    }

    @Test
    public void executeCommandsTest() throws IOException, FontFormatException {
        scoreBoardController.commandList = new ArrayList<Command>(Arrays.asList(command1, command2, command3));
        scoreBoardController.executeCommands();
        verify(command1, times(1)).execute();
        verify(command2, times(1)).execute();
        verify(command3, times(1)).execute();
        assertTrue(scoreBoardController.commandList.isEmpty());
        verifyNoMoreInteractions(command1, command2, command3);
    }

    @Test
    public void executeTest() throws IOException, FontFormatException {
        Game game = mock(Game.class);
        when(game.getEndingResult()).thenReturn(5);
        GUI gui = mock(GUI.class);
        when(game.getGUI()).thenReturn(gui);
        doNothing().when(game).changeTerminalProperty(any(TerminalSize.class),anyInt());
        doNothing().when(game).setState(any());

        when(scoreBoardModel.getScore1()).thenReturn(1);
        when(scoreBoardModel.getScore2()).thenReturn(0);
        scoreBoardController.execute(game, gui);
        verify(scoreBoardModel, times(1)).getScore1();
        verify(scoreBoardModel, times(1)).getScore2();
        verifyNoMoreInteractions(scoreBoardModel);

        reset(scoreBoardModel);
        when(scoreBoardModel.getScore1()).thenReturn(5);
        when(scoreBoardModel.getScore2()).thenReturn(0);
        scoreBoardController.execute(game, gui);
        verify(scoreBoardModel, times(2)).getScore1();
        verify(scoreBoardModel, times(0)).getScore2();
        verifyNoMoreInteractions(scoreBoardModel);

        reset(scoreBoardModel);
        when(scoreBoardModel.getScore1()).thenReturn(1);
        when(scoreBoardModel.getScore2()).thenReturn(5);
        scoreBoardController.execute(game, gui);
        verify(scoreBoardModel, times(2)).getScore1();
        verify(scoreBoardModel, times(1)).getScore2();
        verifyNoMoreInteractions(scoreBoardModel);
    }
}
