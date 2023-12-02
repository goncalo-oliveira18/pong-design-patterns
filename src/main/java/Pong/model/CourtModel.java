package Pong.model;

import Pong.model.creator.factory.CourtFactory;
import Pong.model.creator.factory.DefaultCourtFactory;
import Pong.model.creator.factory.RandomCourtFactory;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;
import Pong.model.elements.PowerBoxModel;

import java.util.ArrayList;
import java.util.List;

public class CourtModel extends Model{
    private List<PaddleModel> paddleList;
    private List<BallModel> ballList;
    private List<PowerBoxModel> powerBoxList;
    private static ScoreBoardModel scoreBoardModel;
    private CourtFactory courtFactory;
    static int PADDLE_HEIGHT=8;
    static int PADDLE_WIDTH=2;
    static int BALL_DIAMETER=1;
    static int POWERBOX_HEIGHT=3;
    static int POWERBOX_WIDTH=3;
    static int COURT_HEIGHT=68;
    static int COURT_WIDTH=110;


    public CourtModel(){
        courtFactory = new DefaultCourtFactory(this);
        ballList = new ArrayList<>();
        paddleList = new ArrayList<>();
        powerBoxList = new ArrayList<>();
        createElements();
    }

    public static int getPaddleHeight(){return PADDLE_HEIGHT;}
    public static int getCourtHeight(){return COURT_HEIGHT;}
    public static int getPowerBoxHeight(){return POWERBOX_HEIGHT;}
    public static int getPaddleWidth(){return PADDLE_WIDTH;}
    public static int getCourtWidth(){return COURT_WIDTH;}
    public static int getPowerBoxWidth(){return POWERBOX_WIDTH;}
    public static int getBallDiameter(){return BALL_DIAMETER;}
    public void setCourtFactory(CourtFactory courtFactory){
        this.courtFactory = courtFactory;
    }
    public void createElements(){
        courtFactory.createElements();
        setCourtFactory(new RandomCourtFactory(this));
    }
    public void setScoreBoardModel(ScoreBoardModel scoreBoardModel){
        this.scoreBoardModel = scoreBoardModel;
    }
    public List<PaddleModel> getPaddles(){
        return paddleList;
    }
    public List<BallModel> getBalls(){return ballList;}
    public List<PowerBoxModel> getPowerBoxes(){return powerBoxList;}
    public ScoreBoardModel getScoreBoardModel(){return scoreBoardModel;}

}
