package Pong.state.menu;

import Pong.GUI.GUI;
import Pong.controller.menu.InstructionController;
import Pong.model.menu.InstructionModel;
import Pong.state.State;
import Pong.view.menu.InstructionView;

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
