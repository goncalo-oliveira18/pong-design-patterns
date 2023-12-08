package Pong.GUI;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFontConfiguration;
import com.googlecode.lanterna.terminal.swing.AWTTerminalFrame;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import javax.imageio.ImageIO;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

class LanternaTerminalTest {

    private Terminal terminal;
    private LanternaTerminal lanternaTerminal;

    @BeforeEach
    void setUp() throws Exception {
        lanternaTerminal = new LanternaTerminal();
        terminal = mock(Terminal.class);
    }

    @Test
    void createScreenTest() throws IOException {
        TerminalSize terminalSize = mock(TerminalSize.class);
        when(terminal.getTerminalSize()).thenReturn(terminalSize);
        Screen screen = lanternaTerminal.createScreen(terminal);
        assertEquals(screen.getTerminalSize(), terminalSize);
        assertNull(screen.getCursorPosition());
    }

    @Test
    void createTerminalTest() throws IOException, FontFormatException {
        AWTTerminalFontConfiguration fontConfig = lanternaTerminal.loadFont(1);
        Terminal terminal = lanternaTerminal.createTerminal(10, 11, fontConfig);
        assertEquals(terminal.getTerminalSize().getColumns(), 10);
        assertEquals(terminal.getTerminalSize().getRows(), 11);

        terminal = lanternaTerminal.createTerminal(15, 2, fontConfig);
        assertEquals(terminal.getTerminalSize().getColumns(), 15);
        assertEquals(terminal.getTerminalSize().getRows(), 2);
    }

    @Test
    void loadFontTest() throws FontFormatException, IOException {
        AWTTerminalFontConfiguration fontConfig = lanternaTerminal.loadFont(10);
        assertEquals(fontConfig.getFontHeight(), 10);

        fontConfig = lanternaTerminal.loadFont(1);
        assertEquals(fontConfig.getFontHeight(), 1);

    }

}
