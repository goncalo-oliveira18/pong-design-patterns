package Pong.model;

import Pong.model.MenuModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MenuModelTest {
    private MenuModel menuModel;
    @BeforeEach
    public void setUp(){
        this.menuModel=new MenuModel();
    }
    @Test
    public void getCurrentOption(){
        assertEquals(0,menuModel.getCurrentOption());
    }
    @Test
    public void setNextOptionTest(){
        assertEquals(1,menuModel.getCurrentOption());
        menuModel.setNextOption();
        assertEquals(2,menuModel.getCurrentOption());
        menuModel.setNextOption();
        assertEquals(3,menuModel.getCurrentOption());
        menuModel.setNextOption();
        assertEquals(1,menuModel.getCurrentOption());
    }
    @Test
    public void setPreviousOptionTest(){
        assertEquals(1,menuModel.getCurrentOption());
        menuModel.setPreviousOption();
        assertEquals(3,menuModel.getCurrentOption());
        menuModel.setPreviousOption();
        assertEquals(2,menuModel.getCurrentOption());
        menuModel.setPreviousOption();
        assertEquals(1,menuModel.getCurrentOption());
    }


}
