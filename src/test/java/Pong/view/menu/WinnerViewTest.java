package Pong.view.menu;

import Pong.GUI.GUI;

import Pong.model.command.ExitCommand;
import Pong.model.command.PlayAgainCommand;
import Pong.model.game.elements.Position;
import Pong.model.menu.WinnerModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class WinnerViewTest {
    private WinnerView winnerView1;
    private WinnerView winnerView2;
    private WinnerModel winnerModel;
    private GUI gui;
    private PlayAgainCommand playAgainCommand;
    private ExitCommand exitCommand;

    @BeforeEach
    public void setUp(){
        gui=mock(GUI.class);
        playAgainCommand=mock(PlayAgainCommand.class);
        exitCommand=mock(ExitCommand.class);
        winnerModel=mock(WinnerModel.class);
        winnerView1=new WinnerView(winnerModel,1);
        winnerView2=new WinnerView(winnerModel,2);
    }
    @Test
    public void drawElementsTest() throws IOException {
        when(winnerModel.getNumOptions()).thenReturn(2);
        when(winnerModel.getOption(0)).thenReturn(playAgainCommand);
        when(winnerModel.getOption(1)).thenReturn(exitCommand);
        when(playAgainCommand.getText()).thenReturn("Play Again");
        when(exitCommand.getText()).thenReturn("Exit");
        when(winnerModel.getCurrentOption()).thenReturn(0);
        winnerView1.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawText(any(Position.class),eq("PLAYER 1 "),eq("#0000FF"));
        verify(gui,times(6)).drawText(any(Position.class),any(String.class),any(String.class));
        verify(gui,times(1)).drawText(any(Position.class),eq("Play Again"),eq("#FFD700"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Exit"),eq("#FFFFFF"));


        reset(gui,winnerModel);
        when(winnerModel.getNumOptions()).thenReturn(2);
        when(winnerModel.getOption(0)).thenReturn(playAgainCommand);
        when(winnerModel.getOption(1)).thenReturn(exitCommand);
        when(playAgainCommand.getText()).thenReturn("Play Again");
        when(exitCommand.getText()).thenReturn("Exit");
        when(winnerModel.getCurrentOption()).thenReturn(1);
        winnerView2.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawText(any(Position.class),eq("PLAYER 2 "),eq("#FF0000"));
        verify(gui,times(6)).drawText(any(Position.class),any(String.class),any(String.class));
        verify(gui,times(1)).drawText(any(Position.class),eq("Play Again"),eq("#FFFFFF"));
        verify(gui,times(1)).drawText(any(Position.class),eq("Exit"),eq("#FFD700"));
    }

}
