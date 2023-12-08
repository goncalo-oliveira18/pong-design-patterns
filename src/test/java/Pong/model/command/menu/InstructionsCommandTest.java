package Pong.model.command.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.command.menu.InstructionsCommand;
import Pong.state.menu.InstructionState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class InstructionsCommandTest {
    private InstructionsCommand instructionsCommand;
    private GUI gui;
    private Game game;
    @BeforeEach
    public void setUp(){
        game= mock(Game.class);
        instructionsCommand=new InstructionsCommand(game);
        gui=mock(GUI.class);
    }
    @Test
    public void getTextTest(){
        assertEquals("Instructions",instructionsCommand.getText());
    }
    @Test
    public void executeTest() throws IOException, FontFormatException {
        Mockito.when(game.getGUI()).thenReturn(gui);
        instructionsCommand.execute();
        Mockito.verify(game,Mockito.times(1)).changeTerminalProperty();
        Mockito.verify(game,Mockito.times(1)).setState(any(InstructionState.class));
    }
}
