package Pong.model.command.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.command.menu.PlayAgainCommand;
import Pong.state.game.GameState;
import Pong.state.menu.GameLengthState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verifyNoMoreInteractions;

public class PlayAgainCommandTest {
    private PlayAgainCommand playAgainCommand;
    private GUI gui;
    private Game game;
    @BeforeEach
    public void setUp(){
        game= mock(Game.class);
        playAgainCommand=new PlayAgainCommand(game);
        gui=mock(GUI.class);
    }
    @Test
    public void getTextTest(){
        assertEquals("Play Again",playAgainCommand.getText());
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        Mockito.when(game.getGUI()).thenReturn(gui);
        playAgainCommand.execute();
        Mockito.verify(game,Mockito.times(1)).setState(any(GameLengthState.class));
        verify(game, times(1)).getGUI();
        verifyNoMoreInteractions(game);
    }
}
