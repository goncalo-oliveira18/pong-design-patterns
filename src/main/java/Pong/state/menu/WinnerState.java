package Pong.state.menu;

import Pong.GUI.GUI;

import Pong.controller.menu.WinnerController;
import Pong.model.menu.WinnerModel;

import Pong.state.State;
import Pong.view.menu.WinnerView;

public class WinnerState extends State<WinnerModel> {
    private int winner;
    public WinnerState(WinnerModel model, GUI gui,int winner) {
        super(model, gui);
        this.winner=winner;
        //Temporary
        createView(model);
    }

    @Override
    public void createController(WinnerModel model) {
        WinnerController tmp = new WinnerController(model);
        controller = tmp;
        gui.clear();
        gui.addObserver(tmp);
    }

    @Override
    public void createView(WinnerModel model) {
        view = new WinnerView(model,winner);

    }
}
