package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.KeyObserver;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.elements.PaddleModel;
import Pong.view.elements.PaddleView;

public class PaddleController extends ElementController implements KeyObserver {
    protected PaddleModel paddleModel;

    public PaddleController(CourtModel model, GUI gui, PaddleModel paddleModel) {
        super(model,gui);
        this.paddleModel = paddleModel;
    }
    @Override
    protected void setView(GUI gui){
        view = new PaddleView(model, gui); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){}

    @Override
    public void execute(Game game) {
    }

    public void movePaddle(Position position) {
        if (canPaddleMove(position)) {
            paddleModel.setPosition(position);
        }
    }

    public boolean canPaddleMove(Position position) {
        if (position.getY()  < 0) {
            return false;
        }
        else if (position.getY() > CourtModel.getCourtHeight() - CourtModel.getPaddleHeight()) {
            return false;
        }
        return true;
    }

    @Override
    public void keyPressed() {
    }

    @Override
    public void moveUp() {
        movePaddle(paddleModel.moveUp());
    }

    @Override
    public void moveDown() {
        movePaddle(paddleModel.moveDown());
    }

}
