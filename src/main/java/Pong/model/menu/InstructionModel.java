package Pong.model.menu;

import java.util.Arrays;
import java.util.List;

public class InstructionModel {
    private List<String> options;
    private int numOption;
    private int currentOption;
    public InstructionModel(){
        currentOption = 0;
        this.options= Arrays.asList("Exit");
        numOption = options.size();
    }
    public int getNumOptions(){
        return numOption;
    }
    public String getOption(int i) {
        return options.get(i);
    }
    public boolean selectedExit() {
        return currentOption==0;
    }
    public int getCurrentOption(){
        return currentOption;
    }

}
