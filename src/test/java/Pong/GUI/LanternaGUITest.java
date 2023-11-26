package Pong.GUI;

import Pong.controller.KeyObserver;
import Pong.controller.elements.PaddleController;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import java.security.Key;
import java.util.Arrays;
import java.util.List;

import com.googlecode.lanterna.terminal.Terminal;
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

}
