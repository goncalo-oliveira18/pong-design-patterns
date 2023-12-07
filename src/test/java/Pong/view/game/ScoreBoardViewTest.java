package Pong.view.game;

import Pong.GUI.GUI;
import Pong.model.game.ScoreBoardModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

public class ScoreBoardViewTest {
    private ScoreBoardView scoreBoardView;
    private ScoreBoardModel scoreBoardModel;
    private GUI gui;
    @BeforeEach
    public void setUp(){
        gui=mock(GUI.class);
        scoreBoardModel=mock(ScoreBoardModel.class);
        scoreBoardView=new ScoreBoardView(scoreBoardModel);
    }
    @Test
    public void drawElementsTest() throws IOException {
        when(scoreBoardModel.getScore1()).thenReturn(0);
        when(scoreBoardModel.getScore2()).thenReturn(1);
        scoreBoardView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawScoreBoard(scoreBoardModel.getScore1(), scoreBoardModel.getScore2());

        reset(scoreBoardModel,gui);
        when(scoreBoardModel.getScore1()).thenReturn(10);
        when(scoreBoardModel.getScore2()).thenReturn(15);
        scoreBoardView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawScoreBoard(scoreBoardModel.getScore1(), scoreBoardModel.getScore2());

    }
}
