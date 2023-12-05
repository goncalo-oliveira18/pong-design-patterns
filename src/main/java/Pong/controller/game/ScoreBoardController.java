package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.model.game.ScoreBoardModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.menu.WinnerModel;
import Pong.model.command.Command;
import Pong.model.command.WinnerCommand;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;

import java.awt.*;
import java.io.IOException;

public class ScoreBoardController extends Controller<ScoreBoardModel> implements CollisionObserver{
    public ScoreBoardController(ScoreBoardModel scoreBoard) {
        super(scoreBoard);
    }

    @Override
    public void execute(Game game, GUI gui) {
        if (model.getScore1()== Game.ENDING_RESULT || model.getScore2() == Game.ENDING_RESULT) {
            int winner = model.getScore1() == Game.ENDING_RESULT ? 1 : 2;
            Command winnerCommand = new WinnerCommand(game, winner);
            try {
                winnerCommand.execute();
            } catch (IOException e) {
            } catch (FontFormatException e) {
            }
        }
    }

    @Override
    public void onBallHitRightSide() {
        model.increaseScore1();
    }

    @Override
    public void onBallHitPaddle(BallModel ball, PaddleModel paddle) {

    }

    @Override
    public void onBallHitPowerBoxBall(PowerBoxBallModel powerBox, BallModel ball) {

    }

    @Override
    public void onBallHitLeftSide() {
        model.increaseScore2();
    }

    @Override
    public void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox) {

    }
}
