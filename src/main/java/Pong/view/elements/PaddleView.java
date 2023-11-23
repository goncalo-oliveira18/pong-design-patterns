package Pong.view.elements;

import Pong.GUI.GUI;
import Pong.model.CourtModel;
import Pong.model.Model;
import Pong.model.elements.PaddleModel;

public class PaddleView extends ElementView{
    public PaddleView(CourtModel paddleModel, GUI gui){
        super(paddleModel, gui);
    }
    public void draw(){}
}
