package Pong.controller;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.elements.*;
import Pong.model.CourtModel;
import Pong.view.CourtView;

public class CourtController extends Controller<CourtModel>{
    //private Gui gui;
    private BallController ballController;
    private PaddleController paddleController;
    private PowerBoxController powerBoxController;
    public CourtController(CourtModel model) {
        super(model);
        paddleController = createPaddleController(model);
        ballController = createBallController(model);
        powerBoxController = createPowerBoxController(model);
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
    @Override
    protected void setView(){
        view = new CourtView(model);
    }

    @Override
    public void execute(Game game, GUI gui) {
        paddleController.execute(game, gui);
        ballController.execute(game, gui);
        powerBoxController.execute(game, gui);
        view.draw(gui);
    }

}
