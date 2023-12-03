package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.InstructionController;
import Pong.controller.MenuController;
import Pong.model.InstructionModel;
import Pong.view.InstructionView;

public class InstructionState extends State<InstructionModel> {


    public InstructionState(InstructionModel model, GUI gui) {
        super(model, gui);
    }

    @Override
    public void createController(InstructionModel model) {
        InstructionController tmp = new InstructionController(model);
        controller = tmp;
        gui.addObserver(tmp);

    }

    @Override
    public void createView(InstructionModel model) {
        view =  new InstructionView(model);
    }
}
