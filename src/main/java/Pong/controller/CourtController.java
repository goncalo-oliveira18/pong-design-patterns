package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.elements.*;
import Pong.model.CourtModel;
import Pong.model.ScoreBoardModel;
import Pong.model.creator.factory.DefaultCourtFactory;
import Pong.model.elements.PowerBoxModel;

public class CourtController extends Controller<CourtModel> implements BallObserver{
    //private Gui gui;
    private BallController ballController;
    private PaddleController paddleController;
    private PowerBoxController powerBoxController;
    private ScoreBoardController scoreBoardController;
    public CourtController(CourtModel model) {
        super(model);
        scoreBoardController = createScoreBoardController(model);
        paddleController = createPaddleController(model);
        ballController = createBallController(model);
        powerBoxController = createPowerBoxController(model);
         ballController.addBallObserver(scoreBoardController);
        ballController.addBallObserver(powerBoxController);
        ballController.addBallObserver(this);
    }
    private PaddleController createPaddleController(CourtModel modelArg){
        return new PaddleController(modelArg, modelArg.getPaddles());
    }
    private BallController createBallController(CourtModel modelArg){
        return new BallController(modelArg, modelArg.getBalls());
    }
    private PowerBoxController createPowerBoxController(CourtModel modelArg){
        return new PowerBoxController(modelArg, modelArg.getPowerBoxes());
    }
    private ScoreBoardController createScoreBoardController(CourtModel modelArg){
        return new ScoreBoardController(modelArg, modelArg.getScoreBoardModel());
    }

    @Override
    public void execute(Game game, GUI gui) {
        paddleController.execute(game, gui);
        ballController.execute(game, gui);
        powerBoxController.execute(game, gui);
    }

    @Override
    public void onBallHitLeftSide() {
        model.setCourtFactory(new DefaultCourtFactory(model));
        model.createElements();
    }

    @Override
    public void onBallHitRightSide() {
        model.setCourtFactory(new DefaultCourtFactory(model));
        model.createElements();
    }

    @Override
    public void onBallHitPaddle() {
        model.createElements();
    }

    @Override
    public void onBallHitPowerBox(PowerBoxModel powerBox) {

    }
}
