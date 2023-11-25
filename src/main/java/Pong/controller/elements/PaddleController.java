package Pong.controller.elements;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.controller.KeyObserver;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.elements.PaddleModel;
import Pong.view.elements.PaddleView;

public class PaddleController extends ElementController implements KeyObserver {
    private PaddleModel paddleModel;

    public PaddleController(CourtModel model, GUI gui, PaddleModel paddleModel) {
        super(model,gui);
        this.paddleModel = paddleModel;
    }
    @Override
    protected void setView(GUI gui){
        view = new PaddleView(model, gui); //vai passar Gui
    }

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
    public void moveUpOne() {
        movePaddle(paddleModel.moveUpOne());
    }
    @Override
    public void moveUpTwo() {
        movePaddle(paddleModel.moveUpTwo());
    }
    @Override
    public void moveDownOne() {
        movePaddle(paddleModel.moveDownOne());
    }
    @Override
    public void moveDownTwo() {
        movePaddle(paddleModel.moveDownTwo());
    }

}
