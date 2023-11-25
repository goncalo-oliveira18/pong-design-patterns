package Pong.model;

import Pong.MyRandom;
import Pong.model.creator.element.BallCreator;
import Pong.model.creator.element.ElementCreator;
import Pong.model.creator.element.PaddleCreator;
import Pong.model.creator.element.PowerBoxCreator;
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
    static int COURT_HEIGHT=50;
    static int COURT_WIDTH=170;


    public CourtModel(){
        powerBoxList = new ArrayList<>();
    }

    public static int getPaddleHeight(){return PADDLE_HEIGHT;}
    public static int getCourtHeight(){return COURT_HEIGHT;}
    public static int getPaddleWidth(){return PADDLE_WIDTH;}
    public static int getCourtWidth(){return COURT_WIDTH;}
    public static int getBallDiameter(){return BALL_DIAMETER;}

    public PaddleModel getPaddle1(){
        return paddle1;
    }
    public PaddleModel getPaddle2(){return paddle2;}
    public BallModel getBall(){return ball;}

}
