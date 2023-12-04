package Pong.controller.game;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.Controller;
import Pong.controller.game.CollisionObserver;
import Pong.model.game.ScoreBoardModel;
import Pong.model.menu.WinnerModel;
import Pong.model.game.elements.BallModel;
import Pong.model.game.elements.PaddleModel;
import Pong.model.game.elements.power.PowerBoxBallModel;
import Pong.model.game.elements.power.PowerBoxPaddleModel;
import Pong.state.WinnerState;

import java.awt.*;
import java.io.IOException;

public class ScoreBoardController extends Controller<ScoreBoardModel> implements CollisionObserver {
    public ScoreBoardController(ScoreBoardModel scoreBoard) {
        super(scoreBoard);
    }

    @Override
    public void execute(Game game, GUI gui) {
        if (model.getScore1()== 10){
            try{
                game.changeTerminalProperty(Game.DEFAULT_TERMINAL_SIZE,Game.DEFAULT_FONT_SIZE);
            }catch(IOException e){
            }catch (FontFormatException e){
            }
            game.setState(new WinnerState(new WinnerModel(), game.getGUI(),1));
        }
        if (model.getScore2()==10) {
            try{
                game.changeTerminalProperty(Game.DEFAULT_TERMINAL_SIZE,Game.DEFAULT_FONT_SIZE);
            }catch(IOException e){
            }catch (FontFormatException e){
            }
            game.setState(new WinnerState(new WinnerModel(), game.getGUI(), 2));
        }
    }

    @Override
    public void onBallHitRightSide() {
        model.increaseScore1();
    }

    @Override
    public void onBallHitLeftSide() {
        model.increaseScore2();
    }

    @Override
    public void onBallHitPaddle(BallModel ball, PaddleModel paddle) {
    }

    @Override
    public void onBallHitPowerBoxBall(PowerBoxBallModel powerBox, BallModel ball) {

    }

    @Override
    public void onBallHitPowerBoxPaddle(PowerBoxPaddleModel powerBox) {

    }
}
