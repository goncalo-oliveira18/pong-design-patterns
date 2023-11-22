package Pong.controller.elements;

import Pong.Game;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.Model;
import Pong.view.elements.PaddleView;

import static Pong.model.CourtModel.PADDLE_HEIGHT;

public class PaddleController extends ElementController{
    public PaddleController(Model courtModel){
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
    }
}

