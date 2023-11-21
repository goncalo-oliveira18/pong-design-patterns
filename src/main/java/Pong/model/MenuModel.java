package Pong.model;

public class MenuModel extends Model{
    private int numOption;
    private int currentOption;
    public MenuModel(){
        numOption = 3;
        currentOption = 1;
    }
    public int getCurrentOption(){
        return currentOption;
    }
    public void setNextOption(){
        currentOption++;
        if(currentOption > numOption) currentOption = 1;
    }
    public void setPreviousOption(){
        currentOption--;
        if(currentOption < 1) currentOption = 1;
    }

}
