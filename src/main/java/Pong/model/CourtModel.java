package Pong.model;

import Pong.MyRandom;
import Pong.model.creator.BallCreator;
import Pong.model.creator.ElementCreator;
import Pong.model.creator.PaddleCreator;
import Pong.model.creator.PowerBoxCreator;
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
    private ElementCreator<BallModel> ballCreator;
    private ElementCreator<PaddleModel> paddleCreator;
    private ElementCreator<PowerBoxModel> powerBoxCreator;
    static int PADDLE_HEIGHT=8;
    static int PADDLE_WIDTH=4;
    static int BALL_DIAMETER=2;
    static int COURT_HEIGHT=50;
    static int COURT_WIDTH=170;


    public CourtModel(){
        powerBoxCreator = new PowerBoxCreator(new MyRandom());
        paddleCreator = new PaddleCreator();
        ballCreator = new BallCreator();
        newPaddles();
        newBall();
        powerBoxList = new ArrayList<>();
    }

    public static int getPaddleHeight(){return PADDLE_HEIGHT;}
    public static int getCourtHeight(){return COURT_HEIGHT;}
    public static int getPaddleWidth(){return PADDLE_WIDTH;}
    public static int getBallDiameter(){return BALL_DIAMETER;}
    public void newPaddles(){
        this.paddle1= paddleCreator.create(0,(COURT_HEIGHT/2)-(PADDLE_HEIGHT/2),PADDLE_WIDTH,PADDLE_HEIGHT);
        this.paddle2= paddleCreator.create(COURT_WIDTH-PADDLE_WIDTH,(COURT_HEIGHT/2)-(PADDLE_HEIGHT/2),PADDLE_WIDTH,PADDLE_HEIGHT);
    }
    public void newBall(){
        this.ball=ballCreator.create((COURT_WIDTH/2)-(BALL_DIAMETER/2),(COURT_HEIGHT/2)-(BALL_DIAMETER/2),BALL_DIAMETER, BALL_DIAMETER);
    }
    /*
    public void newPowerBox(){
        this.powerBoxList.add(PowerBoxCreator.create((COURT_WIDTH/2)-(BALL_DIAMETER/2),(COURT_HEIGHT/2)-(BALL_DIAMETER/2),BALL_DIAMETER, BALL_DIAMETER));
    }*/
    public PaddleModel getPaddle1(){
        return paddle1;
    }
    public PaddleModel getPaddle2(){return paddle2;}
    public BallModel getBall(){return ball;}

}
