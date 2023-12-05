package Pong.view.game;
import Pong.GUI.GUI;
import Pong.model.game.CourtModel;
import Pong.model.game.elements.Position;
import Pong.model.game.elements.ElementModel;
import Pong.view.View;
import Pong.view.game.elements.BallView;
import Pong.view.game.elements.ElementView;
import Pong.view.game.elements.PaddleView;
import Pong.view.game.elements.PowerBoxPaddleView;
import Pong.view.game.elements.PowerBoxBallView;

import java.util.List;

public class CourtView extends View<CourtModel> {
    public CourtView(CourtModel courtModel){super(courtModel);}
    @Override
    public void drawElements(GUI gui){
       // System.out.println( model.getPaddles().size());
        drawElements(gui, model.getPaddles(), new PaddleView());
        drawElements(gui, model.getBalls(), new BallView());
        gui.drawCourt();
        drawElements(gui, model.getPowerBoxesBall(), new PowerBoxBallView());
        drawElements(gui, model.getPowerBoxesPaddle(), new PowerBoxPaddleView());
        gui.drawText(new Position(3, 65 ),"EXIT" , "#FFD700" );

    }

    private <T extends ElementModel> void drawElements(GUI gui, List<T> elements, ElementView<T> viewer) {
        for (T element : elements)
            drawElement(gui, element, viewer);
    }

    private <T extends ElementModel> void drawElement(GUI gui, T element, ElementView<T> viewer) {
        viewer.draw(element, gui);
    }

}
