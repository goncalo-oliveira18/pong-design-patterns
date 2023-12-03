package Pong.GUI;

import Pong.controller.KeyObserver;
import Pong.model.CourtModel;
import Pong.model.elements.PaddleModel;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import Pong.model.Position;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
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
    public void testDrawPaddle() {
        TextGraphics textGraphics = mock(TextGraphics.class);
        Position position = new Position(5, 10);
        TextColor color = TextColor.ANSI.BLUE;
        when(screen.newTextGraphics()).thenReturn(textGraphics);
        PaddleModel paddleModel = mock(PaddleModel.class);
        when(paddleModel.getWidth()).thenReturn(8);
        when(paddleModel.getHeight()).thenReturn(2);
        when(paddleModel.getColor()).thenReturn(color);
        when(paddleModel.getPosition()).thenReturn(position);

        gui.drawPaddle(paddleModel);

        verify(screen, times(1)).newTextGraphics();
        verify(textGraphics, times(1)).setBackgroundColor(color);
        TerminalPosition expectedTopLeftCorner = new TerminalPosition(position.getX(), position.getY());
        TerminalSize expectedPaddleSize = new TerminalSize(8, 2);
        verify(textGraphics).fillRectangle(expectedTopLeftCorner, expectedPaddleSize, ' ');
    }

}
