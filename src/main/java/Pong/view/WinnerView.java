package Pong.view;

import Pong.GUI.GUI;

import Pong.model.Position;
import Pong.model.WinnerModel;

public class WinnerView extends View<WinnerModel>{
    private int winner;
    public WinnerView(WinnerModel model, int winner) {
        super(model);
        this.winner=winner;
    }

    @Override
    public void drawElements(GUI gui) {
        if(winner==1){
            gui.drawText(new Position(5, 5), "PLAYER 1 ","#0000FF");gui.drawText(new Position(14, 5), "WON","#FFFFFF");
        }
        if(winner==2){
            gui.drawText(new Position(5, 5), "PLAYER 2 ","#FF0000");gui.drawText(new Position(14, 5), "WON","#FFFFFF");
        }
        for (int i = 0; i < model.getNumOptions(); i++) {
            gui.drawText(new Position(5, 12 + i*2), model.getOption(i), i == model.getCurrentOption() ? "#FFD700" : "#FFFFFF");
            if(i == model.getCurrentOption()) gui.drawText(new Position(4,12+i * 2), "~", "#9fd12d");
        }
    }
}
