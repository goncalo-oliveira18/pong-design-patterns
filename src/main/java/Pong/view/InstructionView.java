package Pong.view;

import Pong.GUI.GUI;
import Pong.model.InstructionModel;
import Pong.model.Position;
import com.googlecode.lanterna.TextColor;

public class InstructionView extends View<InstructionModel> {


    public InstructionView(InstructionModel model) {
        super(model);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(5, 3), "INSTRUCTIONS", "#FFFFFF");
        gui.drawText(new Position(5,13),"    Use the Q key to close the application;","#FFFFFF");
        gui.drawText(new Position(5,20),"INSIDE THE GAME:","#FFFFFF");
        gui.drawText(new Position(5,25),"   The player on the left moves up using the W key and down using the S key;","#FFFFFF");
        gui.drawText(new Position(5,28),"   The player on the left moves up using the arrowUp key and down using the arrowDown key;","#FFFFFF");
        gui.drawText(new Position(5,31),"   The purple powerboxes have effect on the paddles;","#FFFFFF");
        gui.drawPowerbox(new Position(60,30),TextColor.Factory.fromString("#8A2BE2"));
        gui.drawText(new Position(5,34),"   The yellow powerboxes have effect on the ball;","#FFFFFF");
        gui.drawPowerbox(new Position(60,34), TextColor.Factory.fromString("#CCCC00"));
        gui.drawText(new Position(5,37),"   Use the ENTER key to leave the game;","#FFFFFF");
        gui.drawText(new Position(5,44),"INSIDE THE MENU:","#FFFFFF");
        gui.drawText(new Position(5,49),"   To navigate within the menu use the ARROWUP and ARROWDOWN key;","#FFFFFF");
        gui.drawText(new Position(5,52),"   Use the ENTER key to select the option;","#FFFFFF");


        for (int i = 0; i < model.getNumOptions(); i++) {
            gui.drawText(new Position(5, 65 + i), model.getOption(i), i == model.getCurrentOption() ? "#FFD700" : "#FFFFFF");
        }
    }
}
