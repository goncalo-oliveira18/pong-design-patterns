package Pong.controller.menu;

import Pong.controller.KeyObserver;
import Pong.model.menu.InstructionModel;

public class InstructionController extends MenuController<InstructionModel> implements KeyObserver {
    public InstructionController(InstructionModel model) {
        super(model);
    }

}
