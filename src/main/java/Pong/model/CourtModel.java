package Pong.model;

import Pong.model.elements.BallModel;
import Pong.model.elements.PaddleModel;
import Pong.model.elements.PowerBoxModel;

import java.util.ArrayList;
import java.util.List;

public class CourtModel extends Model{
    private PaddleModel paddle1;
    private PaddleModel paddle2;
    private BallModel ball;
    private List<PowerBoxModel> powerBoxList;
    static int PADDLE_HEIGHT=8;
    static int PADDLE_WIDTH=4;
    static int BALL_DIAMETER=2;
    static int COURT_HEIGHT=50;
    static int COURT_WIDTH=170;


    public CourtModel(){
        newPaddles();
        newBall();
        powerBoxList = new ArrayList<>();
    }
    public void newPaddles(){
        this.paddle1=new PaddleModel(0,(COURT_HEIGHT/2)-(PADDLE_HEIGHT/2),PADDLE_WIDTH,PADDLE_HEIGHT);
        this.paddle2=new PaddleModel(COURT_WIDTH-PADDLE_WIDTH,(COURT_HEIGHT/2)-(PADDLE_HEIGHT/2),PADDLE_WIDTH,PADDLE_HEIGHT);
    }
    public static int getPaddleHeight(){return PADDLE_HEIGHT;}
    public static int getCourtHeight(){return COURT_HEIGHT;}
    public static int getPaddleWidth(){return PADDLE_WIDTH;}
    public static int getBallDiameter(){return BALL_DIAMETER;}
    public void newBall(){
        this.ball=new BallModel((COURT_WIDTH/2)-(BALL_DIAMETER/2),(COURT_HEIGHT/2)-(BALL_DIAMETER/2),BALL_DIAMETER);
    }
    public void newPowerBox(){}
    public PaddleModel getPaddle1(){
        return paddle1;
    }
    public PaddleModel getPaddle2(){return paddle2;}
    public BallModel getBall(){return ball;}

}
