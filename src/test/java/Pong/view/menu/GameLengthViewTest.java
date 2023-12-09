package Pong.view.menu;

import Pong.GUI.GUI;
import Pong.model.command.menu.*;
import Pong.model.game.elements.Position;
import Pong.model.menu.GameLengthMenuModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class GameLengthViewTest {
    private GameLengthView view;
    private GUI gui;
    private GameLengthMenuModel model;
    private ShortGameCommand shortCommand;
    private MediumGameCommand mediumCommand;
    private LongGameCommand longCommand;
    @BeforeEach
    public void setUp(){
        shortCommand =mock(ShortGameCommand.class);
        mediumCommand =mock(MediumGameCommand.class);
        longCommand =mock(LongGameCommand.class);
        gui=mock(GUI.class);
        model =mock(GameLengthMenuModel.class);
        view =new GameLengthView(model);
    }
    @Test
    public void drawElementsTest() throws IOException {
        when(model.getNumOptions()).thenReturn(3);
        when(model.getOption(0)).thenReturn(shortCommand);
        when(model.getOption(1)).thenReturn(mediumCommand);
        when(model.getOption(2)).thenReturn(longCommand);
        when(shortCommand.getText()).thenReturn("Short game: 3 points winner");
        when(mediumCommand.getText()).thenReturn("Medium game: 5 points winner");
        when(longCommand.getText()).thenReturn("Long game: 10 points winner");
        when(model.getCurrentOption()).thenReturn(0);
        view.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawText(any(Position.class),eq("Short game: 3 points winner"),eq("#FFD700"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Medium game: 5 points winner"),eq("#FFFFFF"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Long game: 10 points winner"),eq("#FFFFFF"));
        verify(gui,times(9)).drawText(any(Position.class),any(String.class),any(String.class));

        reset(model,gui);
        when(model.getNumOptions()).thenReturn(3);
        when(model.getOption(0)).thenReturn(shortCommand);
        when(model.getOption(1)).thenReturn(mediumCommand);
        when(model.getOption(2)).thenReturn(longCommand);
        when(shortCommand.getText()).thenReturn("Short game: 3 points winner");
        when(mediumCommand.getText()).thenReturn("Medium game: 5 points winner");
        when(longCommand.getText()).thenReturn("Long game: 10 points winner");
        when(model.getCurrentOption()).thenReturn(1);
        view.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawText(any(Position.class),eq("Short game: 3 points winner"),eq("#FFFFFF"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Medium game: 5 points winner"),eq("#FFD700"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Long game: 10 points winner"),eq("#FFFFFF"));
        verify(gui,times(9)).drawText(any(Position.class),any(String.class),any(String.class));

        reset(model,gui);
        when(model.getNumOptions()).thenReturn(3);
        when(model.getOption(0)).thenReturn(shortCommand);
        when(model.getOption(1)).thenReturn(mediumCommand);
        when(model.getOption(2)).thenReturn(longCommand);
        when(shortCommand.getText()).thenReturn("Short game: 3 points winner");
        when(mediumCommand.getText()).thenReturn("Medium game: 5 points winner");
        when(longCommand.getText()).thenReturn("Long game: 10 points winner");
        when(model.getCurrentOption()).thenReturn(2);
        view.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawText(any(Position.class),eq("Short game: 3 points winner"),eq("#FFFFFF"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Medium game: 5 points winner"),eq("#FFFFFF"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Long game: 10 points winner"),eq("#FFD700"));
        verify(gui,times(9)).drawText(any(Position.class),any(String.class),any(String.class));

    }
}
