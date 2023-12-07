package Pong.view.game;

import Pong.GUI.GUI;
import Pong.model.creator.factory.CourtFactory;
import Pong.model.game.CourtModel;
import Pong.model.game.PlayModel;
import Pong.model.game.ScoreBoardModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;

import static org.mockito.Mockito.*;

public class PlayViewTest {
    private PlayView playView;
    private CourtModel courtModel;
    private ScoreBoardModel scoreBoardModel;
    private GUI gui;
    private PlayModel playModel;
    @BeforeEach
    public void setUp(){
        courtModel=mock(CourtModel.class);
        scoreBoardModel=mock(ScoreBoardModel.class);
        gui=mock(GUI.class);
        playModel=mock(PlayModel.class);
        when(playModel.getScoreBoardModel()).thenReturn(scoreBoardModel);
        when(playModel.getCourtModel()).thenReturn(courtModel);
        playView=new PlayView(playModel);

    }
    @Test
    public void drawScoreBoardTest() throws IOException {
        when(scoreBoardModel.getScore1()).thenReturn(0);
        when(scoreBoardModel.getScore2()).thenReturn(1);
        playView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawScoreBoard(scoreBoardModel.getScore1(), scoreBoardModel.getScore2());
    }
    @Test
    public void drawCourtTest() throws IOException {
        playView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawCourt();
    }

}
