package Pong.model.menu;

import Pong.model.Model;

import java.util.Arrays;
import java.util.List;

public class MenuModel extends Model {
    private List<String> options;
    private int numOption;
    private int currentOption;
    public MenuModel(){
        currentOption = 0;
        this.options= Arrays.asList("Start", "Instructions","Exit");
        numOption = options.size();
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
