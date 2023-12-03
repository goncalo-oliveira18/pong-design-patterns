package Pong.state;

import Pong.GUI.GUI;

import Pong.controller.WinnerController;
import Pong.model.WinnerModel;

import Pong.view.WinnerView;

public class WinnerState extends State<WinnerModel>{
    private int winner;
    public WinnerState(WinnerModel model, GUI gui,int winner) {
        super(model, gui);
        this.winner=winner;
    }

    @Override
    public void createController(WinnerModel model) {
        WinnerController tmp = new WinnerController(model);
        controller = tmp;
        gui.addObserver(tmp);
    }

    @Override
    public void createView(WinnerModel model) {
        view = new WinnerView(model,winner);

    }
}
