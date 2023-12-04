package Pong.view;
import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.Position;
import Pong.model.elements.ElementModel;
import Pong.view.elements.BallView;
import Pong.view.elements.ElementView;
import Pong.view.elements.PaddleView;
import Pong.view.elements.PowerBoxPaddleView;
import Pong.view.elements.PowerBoxBallView;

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
