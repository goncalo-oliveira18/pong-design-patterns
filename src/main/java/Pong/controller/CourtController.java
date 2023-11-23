package Pong.controller;

import Pong.Game;
import Pong.controller.elements.*;
import Pong.model.CourtModel;
import Pong.view.CourtView;

public class CourtController extends Controller<CourtModel>{
    //private Gui gui;
    private BallController ballController;
    private PaddleController paddleController1;
    private PaddleController paddleController2;
    private PowerBoxController powerBoxController;
    public CourtController(CourtModel model) {//vai receber Gui para o MenuView
        super(model);
        paddleController1 = createPaddleController1(model);
        paddleController2=createPaddleController2(model);
        ballController = createBallController(model);
        powerBoxController = createPowerBoxController(model);
    }
    private PaddleController createPaddleController1(CourtModel modelArg){
        return new PaddleController(modelArg, modelArg.getPaddle1());
    }
    private PaddleController createPaddleController2(CourtModel modelArg){
        return new PaddleController(modelArg, modelArg.getPaddle2());
    }
    private BallController createBallController(CourtModel modelArg){
        return new BallController(modelArg);
    }
    private PowerBoxController createPowerBoxController(CourtModel modelArg){
        return new PowerBoxController(modelArg);
    }
    @Override
    protected void setView(){
        view = new CourtView(model); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke CourtModel, needs game to change game status

    @Override
    public void execute(Game game) {
        draw();
        paddleController1.execute(game);
        paddleController2.execute(game);
        ballController.execute(game);
        powerBoxController.execute(game);
    }

}
