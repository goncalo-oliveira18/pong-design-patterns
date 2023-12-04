package Pong.model;

import java.util.Arrays;
import java.util.List;

public class InstructionModel extends MenuModel{
    public InstructionModel(){
        super();
        this.options= Arrays.asList("Exit");
        numOption = options.size();
    }
}
