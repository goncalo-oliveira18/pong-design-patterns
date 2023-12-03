package Pong.view;

import Pong.GUI.GUI;
import Pong.model.InstructionModel;
import Pong.model.Position;

public class InstructionView extends View<InstructionModel> {


    public InstructionView(InstructionModel model) {
        super(model);
    }

    @Override
    public void drawElements(GUI gui) {
        gui.drawText(new Position(5, 5), "INSTRUCTIONS", "#FFFFFF");
        gui.drawText(new Position(5,9),"INSIDE THE GAME:","#FFFFFF");
        gui.drawText(new Position(5,12),"+The player on the left moves up using the w key and down using the s key;","#FFFFFF");
        gui.drawText(new Position(5,13),"+The player on the left moves up using the arrowUp key and down using the arrowDown key;","#FFFFFF");
        gui.drawText(new Position(5,14),"+To exit the game use the enter key;","#FFFFFF");
        gui.drawText(new Position(5,18),"INSIDE THE MENU:","#FFFFFF");

        for (int i = 0; i < model.getNumOptions(); i++) {
            gui.drawText(new Position(5, 30 + i), model.getOption(i), i == model.getCurrentOption() ? "#FFD700" : "#FFFFFF");
        }
    }
}
