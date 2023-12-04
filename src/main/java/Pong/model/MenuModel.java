package Pong.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class MenuModel extends Model {
    protected List<String> options;
    protected int numOption;
    protected int currentOption;
    public MenuModel(){
        currentOption = 0;
        options = new ArrayList<>();
    }
    public int getNumOptions(){
        return numOption;
    }
    public String getOption(int i) {
        return options.get(i);
    }
    public boolean selectedStart() {
        return currentOption==0;
    }
    public boolean selectedExit() {
        return currentOption==1;
    }
    public boolean selectedInstructions(){return currentOption==2;}
    public int getCurrentOption(){
        return currentOption;
    }
    public void setNextOption(){
        currentOption++;
        if(currentOption > numOption-1) currentOption = 0;
    }
    public void setPreviousOption(){
        currentOption--;
        if(currentOption < 0) currentOption=numOption-1;
    }

}
