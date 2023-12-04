package Pong.model;

import java.util.Arrays;
import java.util.List;

public class WinnerModel extends MenuModel{
    public WinnerModel(){
        super();
        this.options= Arrays.asList("Play Again", "Exit");
        numOption = options.size();
    }
}
