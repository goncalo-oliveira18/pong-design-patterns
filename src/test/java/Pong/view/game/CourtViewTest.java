package Pong.view.game;

import Pong.GUI.GUI;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.*;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import Pong.model.game.elements.power.PowerStrategy;
import com.googlecode.lanterna.TextColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

public class CourtViewTest {
    private CourtView courtView;
    private GUI gui;
    private CourtModel courtModel;
    private PowerStrategy<BallModel> powerBallStrategy;
    private PowerStrategy<PaddleModel> powerPaddleStrategy;
    @BeforeEach
    public void setUp(){
        powerBallStrategy=mock(PowerStrategy.class);
        powerPaddleStrategy=mock(PowerStrategy.class);
        gui=mock(GUI.class);
        courtModel=new CourtModel();
        courtView=new CourtView(courtModel);
        courtModel.getBalls().add(new BallModel(10,10,3));
        courtModel.getBalls().add(new BallModel(10,20,3));
        courtModel.getPaddles().add(new PaddleModel(4,3,3,10,new PaddleOneStrategy()));
        courtModel.getPaddles().add(new PaddleModel(20,30,3,10,new PaddleTwoStrategy()));
        courtModel.getPaddles().add(new PaddleModel(20,33,3,10,new PaddleTwoStrategy()));
        courtModel.getSpikes().add(new SpikeModel(17,1,3, 3));
        courtModel.getSpikes().add(new SpikeModel(18,2,3, 3));
        courtModel.getPowerBoxesBall().add(new PowerBoxBallModel(1,2,2,2,powerBallStrategy));
        courtModel.getPowerBoxesBall().add(new PowerBoxBallModel(15,13,2,2,powerBallStrategy));
        courtModel.getPowerBoxesPaddle().add(new PowerBoxPaddleModel(26,3,2,2,powerPaddleStrategy));
        courtModel.getPowerBoxesPaddle().add(new PowerBoxPaddleModel(20,3,2,2,powerPaddleStrategy));
    }
    @Test
    public void drawElementsTest(){
        courtView.drawElements(gui);
        verify(gui,times(1)).drawCourt();
        verify(gui,times(1)).drawText(new Position(3,65),"EXIT", "#FFD700" );



    }
    @Test
    public void drawBalls() throws IOException {
        courtView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawBall(new Position(10,10));
        verify(gui,times(1)).drawBall(new Position(10,20));
        verify(gui,times(2)).drawBall(any(Position.class));



    }
    @Test
    public void drawSpikes() throws IOException {
        courtView.draw(gui);
        verify(gui,times(1)).clear();
        verify(gui,times(1)).refresh();
        verify(gui,times(1)).drawSpike(new Position(17,1));
        verify(gui,times(1)).drawSpike(new Position(18,2));




    }
    @Test
    public void drawPaddles() throws IOException {
        courtView.draw(gui);
        verify(gui,times(3)).drawPaddle(any(PaddleModel.class));


    }
    @Test
    public void drawPowerBoxes() throws IOException {
        courtView.draw(gui);
        verify(gui,times(1)).drawPowerBox(new Position(1,2), TextColor.Factory.fromString("#CCCC00"));
        verify(gui,times(1)).drawPowerBox(new Position(15,13), TextColor.Factory.fromString("#CCCC00"));
        verify(gui,times(1)).drawPowerBox(new Position(26,3), TextColor.Factory.fromString("#8A2BE2"));
        verify(gui,times(1)).drawPowerBox(new Position(20,3), TextColor.Factory.fromString("#8A2BE2"));
        verify(gui,times(2)).drawPowerBox(any(Position.class),eq(TextColor.Factory.fromString("#CCCC00")));
        verify(gui,times(2)).drawPowerBox(any(Position.class),eq(TextColor.Factory.fromString("#8A2BE2")));

    }

}
