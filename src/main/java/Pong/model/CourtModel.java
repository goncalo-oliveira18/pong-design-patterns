package Pong.model;

import Pong.model.creator.element.ElementCreator;
import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;
import Pong.model.elements.PowerBoxModel;

import java.util.ArrayList;
import java.util.List;

public class CourtModel extends Model{
    private List<PaddleModel> paddleModelList;
    private List<BallModel> ballModelList;
    private List<PowerBoxModel> powerBoxList;
    private ElementCreator<BallModel> ballCreator;
    private ElementCreator<PaddleModel> paddleCreator;
    private ElementCreator<PowerBoxModel> powerBoxCreator;
    static int PADDLE_HEIGHT=8;
    static int PADDLE_WIDTH=4;
    static int BALL_DIAMETER=2;
    static int POWERBOX_HEIGHT=2;
    static int POWERBOX_WIDTH=2;
    static int COURT_HEIGHT=50;
    static int COURT_WIDTH=170;


    public CourtModel(){
        powerBoxList = new ArrayList<>();
    }

    public static int getPaddleHeight(){return PADDLE_HEIGHT;}
    public static int getCourtHeight(){return COURT_HEIGHT;}
    public static int getPowerBoxHeight(){return POWERBOX_HEIGHT;}
    public static int getPaddleWidth(){return PADDLE_WIDTH;}
    public static int getCourtWidth(){return COURT_WIDTH;}
    public static int getPowerBoxWidth(){return POWERBOX_WIDTH;}
    public static int getBallDiameter(){return BALL_DIAMETER;}

    public List<PaddleModel> getPaddles(){
        return paddleModelList;
    }
    public List<BallModel> getBalls(){return ballModelList;}
    public List<PowerBoxModel> getPowerBoxes(){return powerBoxList;}
}
