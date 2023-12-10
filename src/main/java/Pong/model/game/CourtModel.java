package Pong.model.game;

import Pong.model.Model;
import Pong.model.creator.factory.RandomFactory;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.SpikeModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.util.ArrayList;
import java.util.List;

public class CourtModel extends Model {
    private List<PaddleModel> paddleList;
    private List<BallModel> ballList;
    private List<PowerBoxBallModel> powerBoxBallList;
    private List<PowerBoxPaddleModel> powerBoxPaddleList;
    private List<SpikeModel> spikeList;
    static int PADDLE_HEIGHT=8;
    static int PADDLE_WIDTH=2;
    static int BALL_DIAMETER=1;
    static int POWERBOX_HEIGHT=3;
    static int POWERBOX_WIDTH=3;
    static int SPIKE_WIDTH = 2;
    static int SPIKE_HEIGHT = 2;
    static int COURT_HEIGHT=68;
    static int COURT_WIDTH=110;
    static int MAX_NUM_POWERBOXES = 5;


    public CourtModel(){
        ballList = new ArrayList<>();
        paddleList = new ArrayList<>();
        powerBoxBallList = new ArrayList<>();
        powerBoxPaddleList = new ArrayList<>();
        spikeList = new ArrayList<>();
    }

    public static int getPaddleHeight(){return PADDLE_HEIGHT;}
    public static int getCourtHeight(){return COURT_HEIGHT;}
    public static int getPowerBoxHeight(){return POWERBOX_HEIGHT;}
    public static int getSpikeWidth(){return SPIKE_WIDTH;}
    public static int getSpikeHeight(){return SPIKE_HEIGHT;}
    public static int getPaddleWidth(){return PADDLE_WIDTH;}
    public static int getCourtWidth(){return COURT_WIDTH;}
    public static int getPowerBoxWidth(){return POWERBOX_WIDTH;}
    public static int getBallDiameter(){return BALL_DIAMETER;}
    public static int getMaxNumberOfPowerBoxes(){return MAX_NUM_POWERBOXES;}
    public List<PaddleModel> getPaddles(){
        return paddleList;
    }
    public List<BallModel> getBalls(){return ballList;}
    public List<PowerBoxBallModel> getPowerBoxesBall(){return powerBoxBallList;}
    public List<PowerBoxPaddleModel> getPowerBoxesPaddle(){return powerBoxPaddleList;}
    public List<SpikeModel> getSpikes(){return spikeList;}

}
