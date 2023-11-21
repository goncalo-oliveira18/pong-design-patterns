package Pong.controller;

import Pong.model.CourtModel;
import Pong.view.CourtView;

public class CourtController extends Controller{
    private CourtModel model;
    private CourtView view;
    public CourtController(CourtModel model,CourtView view){
        this.model=model;
        this.view=view;
    }

}
