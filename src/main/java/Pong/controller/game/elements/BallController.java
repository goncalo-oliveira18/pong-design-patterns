package Pong.controller.game.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.game.CollisionObserver;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.Position;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.util.List;

public class BallController extends ElementController implements CollisionObserver {
    List<BallModel> ballModelList;
    PaddleModel lastPaddle;
    public BallController(CourtModel model, List<BallModel> ballModelList){
        super(model);
        this.ballModelList = ballModelList;
    }
    @Override
    public void execute(Game game, GUI gui) {
        moveBall();
    }

    public void moveBall(){
        for(BallModel ball : ballModelList) {
            checkBallColisions();
            ball.setPosition(ball.move());
        }
    }
    public void checkBallColisions(){
        for (BallModel ball:ballModelList){
            if (ball.getPosition().getY()<=0){
                ball.setYDirection(-ball.getYDirection());
            }
            if (ball.getPosition().getY()>= CourtModel.getCourtHeight()-ball.getHeight()){
                ball.setYDirection(-ball.getYDirection());
            }
        }
    }

    private void handleCollisionWithPaddle(BallModel ball, PaddleModel paddle) {
        int penetrationDepth = calculatePenetrationDepth(ball, paddle);
        if (penetrationDepth > 0) {
            ball.setPosition(new Position(ball.getPosition().getX() - ball.getXDirection() * penetrationDepth, ball.getPosition().getY()));
        }
    }

    private int calculatePenetrationDepth(BallModel ball, PaddleModel paddle) {
        int ballRight = ball.getPosition().getX() + CourtModel.getBallDiameter();
        int ballBottom =  ball.getPosition().getY() + CourtModel.getBallDiameter();
        int paddleRight = paddle.getPosition().getX() + paddle.getWidth();
        int paddleBottom = paddle.getPosition().getY() + paddle.getHeight();

        int xPenetration = Math.min(paddleRight - ball.getPosition().getX(), ballRight - paddle.getPosition().getX());
        int yPenetration = Math.min(paddleBottom - ball.getPosition().getY(), ballBottom - paddle.getPosition().getY());

        return Math.min(xPenetration, yPenetration);
    }

    @Override
    public void onBallHitLeftSide() {
    }

    @Override
    public void onBallHitRightSide() {
    }

    @Override
    public void onBallHitPaddle(BallModel ball, PaddleModel paddle) {
        handleCollisionWithPaddle(ball, paddle);
        ball.setXDirection(-ball.getXDirection());
    }

    @Override
    public void onBallHitPowerBoxBall(PowerBoxBallModel powerBox, BallModel ball) {
    }

    @Override
    public void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox) {
    }
}
