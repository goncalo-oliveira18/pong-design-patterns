package Pong.GUI;

import Pong.controller.KeyObserver;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.PaddleModel;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import Pong.model.game.elements.Position;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LanternaGUITest {

    private LanternaGUI gui;
    private KeyObserver keyObserver1;
    private KeyObserver keyObserver2;
    private KeyObserver keyObserver3;
    private KeyStroke keyStroke;
    private Screen screen;
    @BeforeEach
    public void setUp(){
        screen = mock(Screen.class);
        gui = new LanternaGUI(screen);
        keyObserver1 = mock(KeyObserver.class);
        gui.addObserver(keyObserver1);
        keyObserver2 = mock(KeyObserver.class);
        gui.addObserver(keyObserver2);
        keyObserver3 = mock(KeyObserver.class);
        gui.addObserver(keyObserver3);
        keyStroke = mock(KeyStroke.class);

    }

    @Test
    public void testNotifyObservers() {
        gui.notifyObservers(keyStroke);
        verify(keyObserver1).keyPressed(keyStroke);
        verifyNoMoreInteractions(keyObserver1);
        verify(keyObserver2).keyPressed(keyStroke);
        verifyNoMoreInteractions(keyObserver2);
        verify(keyObserver3).keyPressed(keyStroke);
        verifyNoMoreInteractions(keyObserver3);
    }

    @Test
    public void testGetNextAction() throws IOException {
        when(screen.pollInput()).thenReturn(keyStroke);
        when(keyStroke.getKeyType()).thenReturn(KeyType.Character);
        when(keyStroke.getCharacter()).thenReturn('q');

        boolean result = gui.getNextAction();
        assertFalse(result);
        verifyNoInteractions(keyObserver1, keyObserver2, keyObserver3);

        when(keyStroke.getCharacter()).thenReturn('w');
        result = gui.getNextAction();
        assertTrue(result);
        verify(keyObserver1, times(1)).keyPressed(keyStroke);
        verify(keyObserver2, times(1)).keyPressed(keyStroke);
        verify(keyObserver3, times(1)).keyPressed(keyStroke);

        when(screen.pollInput()).thenReturn(null);
        result = gui.getNextAction();
        assertTrue(result);
        verifyNoMoreInteractions(keyObserver1, keyObserver2, keyObserver3);

    }

    @Test
    public void testDrawPaddleNoInversion() {
        TextGraphics textGraphics = mock(TextGraphics.class);
        Position position = new Position(5, 10);
        TextColor backColor = TextColor.ANSI.BLUE;
        TextColor FrontColor = TextColor.ANSI.BLACK;
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        PaddleModel paddleModel = mock(PaddleModel.class);
        when(paddleModel.getWidth()).thenReturn(8);
        when(paddleModel.getHeight()).thenReturn(2);
        when(paddleModel.getColor()).thenReturn(backColor);
        when(paddleModel.getPosition()).thenReturn(position);
        when(paddleModel.getInversion()).thenReturn(false);

        gui.drawPaddle(paddleModel);

        verify(screen, times(1)).newTextGraphics();
        verify(textGraphics, times(1)).setBackgroundColor(backColor);
        verify(textGraphics, times(1)).setForegroundColor(FrontColor);
        TerminalPosition expectedTopLeftCorner = new TerminalPosition(position.getX(), position.getY());
        TerminalSize expectedPaddleSize = new TerminalSize(8, 2);
        verify(textGraphics).fillRectangle(expectedTopLeftCorner, expectedPaddleSize, ' ');

        verifyNoMoreInteractions(textGraphics);
        verifyNoMoreInteractions(screen);
    }

    @Test
    public void testDrawPaddleInversion() {
        TextGraphics textGraphics = mock(TextGraphics.class);
        Position position = new Position(7, 15);
        TextColor backColor = TextColor.ANSI.RED;
        TextColor FrontColor = TextColor.ANSI.BLACK;
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        PaddleModel paddleModel = mock(PaddleModel.class);
        when(paddleModel.getWidth()).thenReturn(5);
        when(paddleModel.getHeight()).thenReturn(4);
        when(paddleModel.getColor()).thenReturn(backColor);
        when(paddleModel.getPosition()).thenReturn(position);
        when(paddleModel.getInversion()).thenReturn(true);

        gui.drawPaddle(paddleModel);

        verify(screen, times(1)).newTextGraphics();
        verify(textGraphics, times(1)).setBackgroundColor(backColor);
        verify(textGraphics, times(1)).setForegroundColor(FrontColor);
        TerminalPosition expectedTopLeftCorner = new TerminalPosition(position.getX(), position.getY());
        TerminalSize expectedPaddleSize = new TerminalSize(5, 4);
        verify(textGraphics).fillRectangle(expectedTopLeftCorner, expectedPaddleSize, ' ');
        verify(textGraphics).fillRectangle(expectedTopLeftCorner, expectedPaddleSize, '!');

        verifyNoMoreInteractions(textGraphics);
        verifyNoMoreInteractions(screen);
    }

    @Test
    public void testDrawPowerBox() {
        TextGraphics textGraphics = mock(TextGraphics.class);
        Position position = mock(Position.class);
        when(position.getX()).thenReturn(5);
        when(position.getY()).thenReturn(8);
        TextColor color = TextColor.ANSI.YELLOW;
        when(screen.newTextGraphics()).thenReturn(textGraphics);

        gui.drawPowerBox(position, color);

        verify(screen, times(1)).newTextGraphics();
        verify(textGraphics, times(1)).setForegroundColor(color);

        TerminalPosition baseTerminalPosition = new TerminalPosition(5, 8);
        verify(textGraphics).setCharacter(baseTerminalPosition, '{');

        TerminalPosition terminalPosition = new TerminalPosition(1, 0).plus(baseTerminalPosition);
        verify(textGraphics).setCharacter(terminalPosition, '-');
        terminalPosition = new TerminalPosition(2, 0).plus(baseTerminalPosition);
        verify(textGraphics).setCharacter(terminalPosition, '}');
        terminalPosition = new TerminalPosition(0, 1).plus(baseTerminalPosition);
        verify(textGraphics).setCharacter(terminalPosition, '@');
        terminalPosition = new TerminalPosition(0, 2).plus(baseTerminalPosition);
        verify(textGraphics).setCharacter(terminalPosition, '[');

        terminalPosition = new TerminalPosition(1, 2).plus(baseTerminalPosition);
        verify(textGraphics).setCharacter(terminalPosition, '_');
        terminalPosition = new TerminalPosition(2, 1).plus(baseTerminalPosition);
        verify(textGraphics).setCharacter(terminalPosition, '^');
        terminalPosition = new TerminalPosition(2, 2).plus(baseTerminalPosition);
        verify(textGraphics).setCharacter(terminalPosition, ']');

        verify(textGraphics, times(1)).setForegroundColor(TextColor.Factory.fromString("#FFFFFF"));
        terminalPosition = new TerminalPosition(1, 1).plus(baseTerminalPosition);
        verify(textGraphics).setCharacter(terminalPosition, '?');

        verifyNoMoreInteractions(textGraphics);
        verifyNoMoreInteractions(screen);

    }

    @Test
    public void testDrawText() {
        TextGraphics textGraphics = mock(TextGraphics.class);
        Position position = mock(Position.class);
        when(position.getX()).thenReturn(5);
        when(position.getY()).thenReturn(10);
        String text = " ";
        String color = "#FFFFFF";
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        gui.drawText(position, text, color);

        verify(screen, times(1)).newTextGraphics();
        verify(textGraphics, times(1)).setForegroundColor(TextColor.Factory.fromString(color));
        verify(textGraphics, times(1)).putString(5, 10, text);

        verifyNoMoreInteractions(textGraphics, screen);
    }

    @Test
    public void testDrawCourt() {
        TextGraphics textGraphics = mock(TextGraphics.class);
        TextColor color = TextColor.ANSI.WHITE;
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        gui.drawCourt();

        verify(screen, times(1)).newTextGraphics();
        verify(textGraphics, times(1)).setForegroundColor(color);
        verify(textGraphics, times(CourtModel.getCourtHeight())).setCharacter(any(TerminalPosition.class), eq('|'));

        verifyNoMoreInteractions(textGraphics, screen);
    }
    @Test
    public void testDrawSpike() {
        TextGraphics textGraphics = mock(TextGraphics.class);
        TextColor color = TextColor.Factory.fromString("#FFD700");
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        gui.drawSpike(new Position(5, 7));

        verify(screen, times(1)).newTextGraphics();
        verify(textGraphics, times(1)).setForegroundColor(color);
        verify(textGraphics, times(1)).setCharacter(new TerminalPosition(5, 7), '#');
        verify(textGraphics, times(1)).setCharacter(new TerminalPosition(5, 6), '%');
        verify(textGraphics, times(1)).setCharacter(new TerminalPosition(6, 7), '&');
        verify(textGraphics, times(1)).setCharacter(new TerminalPosition(6, 6), '<');
        verify(textGraphics, times(1)).enableModifiers(SGR.BOLD);
        verifyNoMoreInteractions(textGraphics, screen);
    }

    @Test
    public void testDrawScoreBoard() {
        TextGraphics textGraphics = mock(TextGraphics.class);
        TextColor color = TextColor.ANSI.WHITE;
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        gui.drawScoreBoard(4, 0);

        verify(screen, times(1)).newTextGraphics();
        verify(textGraphics, times(1)).setForegroundColor(color);
        verify(textGraphics, times(1)).putString((CourtModel.getCourtWidth()/2)-7,2, 4 / 10 +String.valueOf(4%10));
        verify(textGraphics, times(1)).putString((CourtModel.getCourtWidth()/2)+5,2, 0 +String.valueOf(0%10));

        verifyNoMoreInteractions(textGraphics, screen);
    }

    @Test
    public void testDrawBall() {
        TextGraphics textGraphics = mock(TextGraphics.class);
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        String color = "#FFFFFF";
        Position position = mock(Position.class);
        when(position.getX()).thenReturn(2);
        when(position.getY()).thenReturn(3);
        TerminalPosition baseTerminalPosition = new TerminalPosition(2, 3);
        gui.drawBall(position);

        verify(screen, times(1)).newTextGraphics();
        verify(textGraphics, times(1)).setForegroundColor(TextColor.Factory.fromString(color));
        verify(textGraphics, times(1)).setCharacter(baseTerminalPosition, '`');
        verify(textGraphics, times(1)).enableModifiers(SGR.BOLD);
        verifyNoMoreInteractions(textGraphics, screen);
    }
    @Test
    public void refreshTest() throws IOException {
        gui.refresh();
        verify(screen, times(1)).refresh();
        verifyNoMoreInteractions(screen);
    }

    @Test
    public void getObserversTest() throws IOException {
        assertEquals(gui.keyObservers, gui.getObservers());
    }

}
