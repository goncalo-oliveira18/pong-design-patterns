package Pong.state;

import Pong.GUI.GUI;
import Pong.controller.InstructionController;
import Pong.model.InstructionModel;
import Pong.view.InstructionView;

public class InstructionState extends State<InstructionModel> {


    public InstructionState(InstructionModel model, GUI gui) {
        super(model, gui);
    }

    @Override
    public void createController(InstructionModel model) {
        controller=new InstructionController(model);
    }

    @Override
    public void createView(InstructionModel model) {
        view =  new InstructionView(model);
    }
}
