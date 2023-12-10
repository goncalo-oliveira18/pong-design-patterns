package Pong.view.menu;

import Pong.GUI.GUI;
import Pong.model.command.menu.*;

import Pong.model.game.elements.Position;
import Pong.model.menu.InstructionModel;

import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class InstructionViewTest {
    private InstructionView instructionView;
    private GUI gui;
    private InstructionModel instructionModel;
    private ExitCommand exitCommand;
    @BeforeEach
    public void setUp(){
        exitCommand=mock(ExitCommand.class);
        gui=mock(GUI.class);
        instructionModel=mock(InstructionModel.class);
        instructionView=new InstructionView(instructionModel);
    }
    @Test
    public void drawElements() throws IOException {
        when(instructionModel.getNumOptions()).thenReturn(1);
        when(instructionModel.getOption(0)).thenReturn(exitCommand);
        when(exitCommand.getText()).thenReturn("Exit");
        when(instructionModel.getCurrentOption()).thenReturn(0);
        instructionView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui, times(2)).drawPowerBox(any(Position.class), any(TextColor.class));
        verify(gui, times(1)).drawSpike(any(Position.class));
        verify(gui,times(1)).drawText(any(Position.class),eq("Exit"),eq("#FFD700"));
        verify(gui,times(17)).drawText(any(Position.class),any(String.class),any(String.class));

    }
}
