package Pong;

import Pong.controller.CourtController;
import Pong.model.CourtModel;
import Pong.view.CourtView;

public class PongGame {
    public static void main(String[] args) {
        CourtModel courtModel=new CourtModel(170,50);
        CourtView courtView=new CourtView(170,50);
        CourtController courtController=new CourtController(courtModel,courtView);
    }
}
