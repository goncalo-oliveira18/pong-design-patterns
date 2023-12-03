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
            System.out.println("boas");
            gui.drawText(new Position(5, 5), "PLAYER 1 WON!","#FFFFFF");
        }
        if(winner==2){
            System.out.println("boas");
            gui.drawText(new Position(5, 5), "PLAYER 2 WON!","#FFFFFF");
        }
        for (int i = 0; i < model.getNumOptions(); i++) {
            gui.drawText(new Position(5, 9 + i), model.getOption(i), i == model.getCurrentOption() ? "#FFD700" : "#FFFFFF");
        }
    }
}
