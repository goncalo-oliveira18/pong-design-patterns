package Pong.controller.elements;

import Pong.Game;
import Pong.controller.KeyObserver;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.Model;
import Pong.view.elements.PaddleView;



public class PaddleController extends ElementController implements KeyObserver {
    public PaddleController(CourtModel courtModel){
        super(courtModel);
    }
    @Override
    protected void setView(){
        view = new PaddleView(getModel()); //vai passar Gui
    }
    @Override
    protected void processKey(Game game){} //will invoke CourtModel, needs game to change game status

    @Override
    public void execute(Game game) {
    }

    public void movePaddle(Position position, int player) {
        if (player == 1) {
            if (canPaddleMove(position)) {
                model.getPaddle1().setPosition(position);
            }
        } else if (player == 2) {
            if (canPaddleMove(position)) {
                model.getPaddle2().setPosition(position);
            }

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
        movePaddle(model.getPaddle1().moveUp(), 1);
    }

    @Override
    public void moveDown() {
        movePaddle(model.getPaddle1().moveDown(), 1);
    }
}


