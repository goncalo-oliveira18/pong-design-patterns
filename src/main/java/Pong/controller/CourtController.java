package Pong.controller;

import Pong.model.CourtModel;
import Pong.view.CourtView;

public class CourtController {
    private CourtModel model;
    private CourtView view;
    CourtController(CourtModel model,CourtView view){
        this.model=model;
        this.view=view;
    }

}
