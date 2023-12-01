package Pong.view;
import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.elements.ElementModel;
import Pong.view.elements.BallView;
import Pong.view.elements.ElementView;
import Pong.view.elements.PaddleView;
import Pong.view.elements.PowerBoxView;

import javax.lang.model.element.Element;
import java.util.List;

public class CourtView extends View<CourtModel> {
    public CourtView(CourtModel courtModel){super(courtModel);}
    @Override
    public void drawElements(GUI gui){
        drawElements(gui, model.getPaddles(), new PaddleView());
        drawElements(gui, model.getBalls(), new BallView());
        drawElements(gui, model.getPowerBoxes(), new PowerBoxView());
        ScoreBoardView a = new ScoreBoardView(model.getScoreBoardModel());
        a.drawElements(gui);
        gui.drawCourt();
    }

    private <T extends ElementModel> void drawElements(GUI gui, List<T> elements, ElementView<T> viewer) {
        for (T element : elements)
            drawElement(gui, element, viewer);
    }

    private <T extends ElementModel> void drawElement(GUI gui, T element, ElementView<T> viewer) {
        viewer.draw(element, gui);
    }
}
