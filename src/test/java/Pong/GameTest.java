package Pong;

import Pong.GUI.GUI;
import Pong.GUI.LanternaGUI;
import Pong.model.Model;
import Pong.state.State;
import com.googlecode.lanterna.TerminalSize;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GameTest {

    private Game game;
    private GUI gui;
    private State state;
    static class ModelStub extends Model {
        public ModelStub(){}
    }
    @BeforeEach
    public void setUp() throws IOException, FontFormatException {
        state = mock(State.class);
        gui = mock(GUI.class);
        game = new Game(gui);
        game.setState(state);

    }
    @Test
    public void setStateTest(){
        State state2 = mock(State.class);
        assertEquals(state, game.state);
        game.setState(state2);
        assertEquals(state2, game.state);
        verifyNoMoreInteractions(state, state2);
    }

    @Test
    public void changeGuiTest() throws IOException {
        reset(gui);
        GUI gui2 = mock(GUI.class);
        GUI gui3 = mock(GUI.class);
        game.changeGui(gui2);
        verify(gui, times(1)).close();
        assertEquals(gui2, game.gui);
        game.changeGui(gui3);
        verify(gui2, times(1)).close();
        assertEquals(gui3, game.gui);
        verifyNoMoreInteractions(gui, gui2, gui3);
    }

    @Test
    public void changeTerminalPropertyTest() throws IOException, FontFormatException {
        Game gameSpy = spy(game);
        GUI oldGui = gameSpy.gui;
        gameSpy.changeTerminalProperty();
        verify(gameSpy, times(1)).changeTerminalProperty();
        verify(gameSpy, times(1)).changeGui(any(LanternaGUI.class));
        GUI newGui = gameSpy.gui;
        assertNotEquals(oldGui, newGui);
        verifyNoMoreInteractions(gameSpy);
        reset(gameSpy);

        TerminalSize terminalSize = new TerminalSize(10, 10);
        gameSpy.changeTerminalProperty(terminalSize, 10);
        verify(gameSpy, times(1)).changeTerminalProperty(terminalSize, 10);
        verify(gameSpy, times(1)).changeGui(any(LanternaGUI.class));
        assertNotEquals(newGui, gameSpy.gui);
        verifyNoMoreInteractions(gameSpy);

    }

    @Test
    public void runTestQStoppage() throws IOException {
        reset(gui);
        when(gui.getNextAction()).thenReturn(false);
        doNothing().when(state).update(game, gui);
        game.run();
        verify(gui, times(1)).clear();
        verify(gui, times(1)).getNextAction();
        verify(state, times(1)).update(game, gui);
        verify(gui, times(1)).refresh();
        verify(gui, times(1)).close();
        verifyNoMoreInteractions(gui, state);
    }

    @Test
    public void runTestNullStateStoppage() throws IOException {
        reset(gui);
        when(gui.getNextAction()).thenReturn(true);
        class StateStub extends State<ModelStub>{
            public StateStub(ModelStub model, GUI gui) {
                super(model, gui);
            }
            @Override
            public void createController(ModelStub model) {
                //Do nothing
            }

            @Override
            public void createView(ModelStub model) {
                //Do nothing
            }

            @Override
            public void update(Game game, GUI gui){
                game.state = null;
            }
        }
        game.state = new StateStub(new ModelStub(), gui);
        game.run();
        verify(gui, times(1)).clear();
        verify(gui, times(1)).getNextAction();
        verify(gui, times(1)).refresh();
        verify(gui, times(1)).close();
        assertNull(game.state);
        verifyNoMoreInteractions(gui);
    }

    @Test
    public void getGUITest(){
        assertEquals(gui, game.getGUI());
    }
    @Test
    public void setEndingResultTest(){
        game.endingResult = 5;
        int endingResult1 = 10;
        assertNotEquals(endingResult1, game.endingResult);
        game.setEndingResult(endingResult1);
        assertEquals(endingResult1, game.endingResult);
        int endingResult2 = 3;
        game.setEndingResult(endingResult2);
        assertEquals(endingResult2, game.endingResult);
    }

    @Test
    public void getEndingResultTest(){
        game.endingResult = 5;
        assertEquals(5, game.getEndingResult());
        game.endingResult = 7;
        assertEquals(7, game.getEndingResult());
    }

}
