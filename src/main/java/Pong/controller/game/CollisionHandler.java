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

public class CollisionHandler {
    private BallController ballController;
    private PowerBoxController powerBoxController;
    private ScoreBoardController scoreBoardController;
    private PlayController playController;
    private PaddleModel lastTouched;
    public CollisionHandler(BallController ballController, PowerBoxController powerBoxController, ScoreBoardController scoreBoardController, PlayController playController){
        this.ballController = ballController;
        this.powerBoxController = powerBoxController;
        this.scoreBoardController = scoreBoardController;
        this.playController = playController;
    }

    public void onBallHitLeftSide() {
        Command command = new RightScoreCommand(scoreBoardController.getModel());
        scoreBoardController.addCommand(command);
        playController.createControllers();
    }

    public void onBallHitRightSide() {
        Command command = new LeftScoreCommand(scoreBoardController.getModel());
        scoreBoardController.addCommand(command);
        playController.createControllers();
    }

    public void onBallHitPaddle(BallModel ball, PaddleModel paddle) {
        Command commandBall = new InvertBallDirCommand(ball);
        Command commandPlay = new CreatePowerBoxCommand(playController);
        ballController.addCommand(commandBall);
        powerBoxController.addCommand(commandPlay);
        lastTouched = paddle;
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
