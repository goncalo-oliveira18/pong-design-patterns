package Pong.model;

import java.util.Arrays;
import java.util.List;

public class MainMenuModel extends MenuModel{
    public MainMenuModel(){
        super();
        this.options= Arrays.asList("Start", "Instructions","Exit");
        numOption = options.size();
    }
    public boolean selectedInstructions(){return currentOption==1;}
}
