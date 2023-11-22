package Pong.controller;

import Pong.Game;
import Pong.controller.elements.BallController;
import Pong.controller.elements.PaddleController;
import Pong.controller.elements.PowerBoxController;
import Pong.model.CourtModel;
import Pong.model.MenuModel;
import Pong.model.Model;
import Pong.view.CourtView;
import Pong.view.MenuView;
import Pong.view.View;

public class CourtController extends Controller<CourtModel>{
    //private Gui gui;
    private BallController ballController;
    private PaddleController paddleController;
    private PowerBoxController powerBoxController;
    public CourtController(CourtModel courtModel) {//vai receber Gui para o MenuView
        super(courtModel);
        paddleController = createPaddleController(model);
        ballController = createBallController(model);
        powerBoxController = createPowerBoxController(model);
    }
    private PaddleController createPaddleController(CourtModel modelArg){
        return new PaddleController(modelArg);
    }
    private BallController createBallController(CourtModel modelArg){
        return new BallController(modelArg);
    }
    private PowerBoxController createPowerBoxController(CourtModel modelArg){
        return new PowerBoxController(modelArg);
    }
    @Override
    protected void setView(){
        view = new CourtView(getModel()); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke CourtModel, needs game to change game status

    @Override
    public void execute(Game game) {
        draw();
        paddleController.execute(game);
        ballController.execute(game);
        powerBoxController.execute(game);
    }

}
