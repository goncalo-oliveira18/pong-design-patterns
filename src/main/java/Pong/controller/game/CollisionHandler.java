package Pong.controller.game;
import Pong.controller.game.elements.BallController;
import Pong.controller.game.elements.PaddleController;
import Pong.controller.game.elements.PowerBoxController;
import Pong.model.command.Command;
import Pong.model.command.game.*;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import com.googlecode.lanterna.TextColor;

public class CollisionHandler {
    private BallController ballController;
    private PowerBoxController powerBoxController;
    private ScoreBoardController scoreBoardController;
    private PlayController playController;
    PaddleModel lastTouched;
    public CollisionHandler(BallController ballController, PowerBoxController powerBoxController, ScoreBoardController scoreBoardController, PlayController playController){
        this.ballController = ballController;
        this.powerBoxController = powerBoxController;
        this.scoreBoardController = scoreBoardController;
        this.playController = playController;
    }

    public void onBallHitLeftSide() {
        Command commandScore = new RightScoreCommand(scoreBoardController.getModel());
        Command commandPlay = new RestartCourtCommand(playController.getModel());
        scoreBoardController.addCommand(commandScore);
        playController.addCommand(commandPlay);
    }

    public void onBallHitSpike() {
        Command commandScore;
        if(lastTouched.getColor() == TextColor.ANSI.BLUE){
            commandScore = new RightScoreCommand(scoreBoardController.getModel());
        }
        else {
            commandScore = new LeftScoreCommand(scoreBoardController.getModel());
        }
        Command commandPlay = new RestartCourtCommand(playController.getModel());
        scoreBoardController.addCommand(commandScore);
        playController.addCommand(commandPlay);
    }

    public void onBallHitRightSide() {
        Command commandScore = new LeftScoreCommand(scoreBoardController.getModel());
        Command commandPlay = new RestartCourtCommand(playController.getModel());
        scoreBoardController.addCommand(commandScore);
        playController.addCommand(commandPlay);
    }

    public void onBallHitPaddle(BallModel ball, PaddleModel paddle) {
        Command commandBall = new InvertBallDirCommand(ball);
        Command commandPlay = new CreatePowerBoxCommand(playController);
        ballController.addCommand(commandBall);
        playController.addCommand(commandPlay);
        lastTouched = paddle;
        ballController.handleCollisionWithPaddle(ball, paddle);
    }

    public void onBallHitPowerBoxBall(PowerBoxBallModel powerBox, BallModel ball) {
        Command command = new PowerBoxBallHitCommand(powerBox, ball);
        powerBoxController.addCommand(command);
        powerBoxController.addPowerBoxBallRemoval(powerBox);
    }

    public void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox) {
        Command command = new PowerBoxPaddleHitCommand(powerBox, lastTouched);
        powerBoxController.addCommand(command);
        powerBoxController.addPowerBoxPaddleRemoval(powerBox);

    }
}
