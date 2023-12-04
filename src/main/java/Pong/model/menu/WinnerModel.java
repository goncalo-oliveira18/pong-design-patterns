package Pong.model.menu;

import java.util.Arrays;
import java.util.List;

public class WinnerModel {
    private List<String> options;
    private int numOption;
    private int currentOption;
    public WinnerModel(){
        currentOption = 0;
        this.options= Arrays.asList("Play Again", "Exit");
        numOption = options.size();
    }
    public int getNumOptions(){
        return numOption;
    }
    public String getOption(int i) {
        return options.get(i);
    }
    public boolean selectedPlayAgain() {
        return currentOption==0;
    }
    public boolean selectedExit() {
        return currentOption==1;
    }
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
