package Pong.view.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.menu.InstructionModel;
import Pong.model.game.elements.Position;
import Pong.view.View;
import com.googlecode.lanterna.TextColor;

public class InstructionView extends View<InstructionModel> {


    public InstructionView(InstructionModel model) {
        super(model);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(5, 6), "INSTRUCTIONS", "#FFFFFF");
        gui.drawText(new Position(5,13),"   Use the Q key to close the application;","#FFFFFF");
        gui.drawText(new Position(5,20),"INSIDE THE GAME:","#FFFFFF");
        gui.drawText(new Position(5,25),"   The Player on the left moves the ", "#FFFFFF");  gui.drawText(new Position(41,25), "paddle", "#0000FF"); gui.drawText(new Position(48,25), "UP using the W key and DOWN using the S key;","#FFFFFF");
        gui.drawText(new Position(5,29),"   The Player on the right moves the ", "#FFFFFF");  gui.drawText(new Position(42,29), "paddle", "#FF0000"); gui.drawText(new Position(49,29), "UP using the arrowUp key and DOWN using the arrowDown key;","#FFFFFF");
        gui.drawText(new Position(5,33),"   The purple powerboxes affect the paddle that last touched the ball;","#FFFFFF");
        gui.drawPowerBox(new Position(2,32),TextColor.Factory.fromString("#8A2BE2"));
        gui.drawText(new Position(5,37),"   The yellow powerboxes affect the ball;","#FFFFFF");
        gui.drawPowerBox(new Position(2,36), TextColor.Factory.fromString("#CCCC00"));
        gui.drawText(new Position(5,41),"   Be careful with the spike moving in the middle of the court;","#FFFFFF");
        gui.drawSpike(new Position(3, 41));
        gui.drawText(new Position(5,45),"   Use the ENTER key to leave the game;","#FFFFFF");

       // gui.drawText(new Position(3, 45), "$","#FFEA00");

      //  gui.drawText(new Position(5,45),"   The first player to reach ","#FFFFFF");  gui.drawText(new Position(34,45), String.valueOf(Game.ENDING_RESULT),"#FFFFFF");  gui.drawText(new Position(36,45)," points wins;","#FFFFFF");
        gui.drawText(new Position(5,48),"INSIDE THE MENU:","#FFFFFF");
        gui.drawText(new Position(5,52),"   To navigate within the menu use the ARROWUP and ARROWDOWN key;","#FFFFFF");
        gui.drawText(new Position(5,56),"   Use the ENTER key to select the option;","#FFFFFF");


        for (int i = 0; i < model.getNumOptions(); i++) {
            gui.drawText(new Position(5, 65 + i), model.getOption(i).getText(), i == model.getCurrentOption() ? "#FFD700" : "#FFFFFF");
        }
    }
}
