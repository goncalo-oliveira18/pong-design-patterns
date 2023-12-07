package Pong.view.menu;

import Pong.GUI.GUI;
import Pong.model.command.Command;
import Pong.model.command.menu.ExitCommand;
import Pong.model.command.menu.InstructionsCommand;
import Pong.model.command.menu.StartCommand;
import Pong.model.game.elements.Position;
import Pong.model.menu.MainMenuModel;
import Pong.model.menu.MenuModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class MenuViewTest {
    private MenuView menuView;
    private GUI gui;
    private MainMenuModel menuModel;
    private StartCommand startCommand;
    private InstructionsCommand instructionsCommand;
    private ExitCommand exitCommand;
    @BeforeEach
    public void setUp(){
        startCommand=mock(StartCommand.class);
        instructionsCommand=mock(InstructionsCommand.class);
        exitCommand=mock(ExitCommand.class);
        gui=mock(GUI.class);
        menuModel=mock(MainMenuModel.class);
        menuView=new MenuView(menuModel);
    }
    @Test
    public void drawElementsTest() throws IOException {
        when(menuModel.getNumOptions()).thenReturn(3);
        when(menuModel.getOption(0)).thenReturn(startCommand);
        when(menuModel.getOption(1)).thenReturn(instructionsCommand);
        when(menuModel.getOption(2)).thenReturn(exitCommand);
        when(startCommand.getText()).thenReturn("Start");
        when(instructionsCommand.getText()).thenReturn("Instructions");
        when(exitCommand.getText()).thenReturn("Exit");
        when(menuModel.getCurrentOption()).thenReturn(0);
        menuView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawText(any(Position.class),eq("Start"),eq("#FFD700"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Instructions"),eq("#FFFFFF"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Exit"),eq("#FFFFFF"));
        verify(gui,times(7)).drawText(any(Position.class),any(String.class),any(String.class));

        reset(menuModel,gui);
        when(menuModel.getNumOptions()).thenReturn(3);
        when(menuModel.getOption(0)).thenReturn(startCommand);
        when(menuModel.getOption(1)).thenReturn(instructionsCommand);
        when(menuModel.getOption(2)).thenReturn(exitCommand);
        when(startCommand.getText()).thenReturn("Start");
        when(instructionsCommand.getText()).thenReturn("Instructions");
        when(exitCommand.getText()).thenReturn("Exit");
        when(menuModel.getCurrentOption()).thenReturn(1);
        menuView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawText(any(Position.class),eq("Start"),eq("#FFFFFF"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Instructions"),eq("#FFD700"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Exit"),eq("#FFFFFF"));
        verify(gui,times(7)).drawText(any(Position.class),any(String.class),any(String.class));

        reset(menuModel,gui);
        when(menuModel.getNumOptions()).thenReturn(3);
        when(menuModel.getOption(0)).thenReturn(startCommand);
        when(menuModel.getOption(1)).thenReturn(instructionsCommand);
        when(menuModel.getOption(2)).thenReturn(exitCommand);
        when(startCommand.getText()).thenReturn("Start");
        when(instructionsCommand.getText()).thenReturn("Instructions");
        when(exitCommand.getText()).thenReturn("Exit");
        when(menuModel.getCurrentOption()).thenReturn(2);
        menuView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawText(any(Position.class),eq("Start"),eq("#FFFFFF"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Instructions"),eq("#FFFFFF"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Exit"),eq("#FFD700"));
        verify(gui,times(7)).drawText(any(Position.class),any(String.class),any(String.class));

    }
}
