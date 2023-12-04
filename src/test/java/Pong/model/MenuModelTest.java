package Pong.model;

import Pong.model.menu.MenuModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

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
        assertEquals(0,menuModel.getCurrentOption());
        menuModel.setNextOption();
        assertEquals(1,menuModel.getCurrentOption());
        menuModel.setNextOption();
        assertEquals(0,menuModel.getCurrentOption());
        menuModel.setNextOption();
        assertEquals(1,menuModel.getCurrentOption());
    }
    @Test
    public void setPreviousOptionTest(){
        assertEquals(0,menuModel.getCurrentOption());
        menuModel.setPreviousOption();
        assertEquals(1,menuModel.getCurrentOption());
        menuModel.setPreviousOption();
        assertEquals(0,menuModel.getCurrentOption());
        menuModel.setPreviousOption();
        assertEquals(1,menuModel.getCurrentOption());
    }
    @Test
    public void getOptionTest(){
        String option;
        option = menuModel.getOption(0);
        assertEquals("Start",option);
        option = menuModel.getOption(1);
        assertEquals("Exit",option);

    }
    @Test
    public void selectStart_ExitTest(){
        boolean start = false;
        boolean exit = false;
        start = menuModel.selectedStart();
        exit = menuModel.selectedExit();
        assertTrue(start);
        assertFalse(exit);
        menuModel.setNextOption();
        start=menuModel.selectedStart();
        exit = menuModel.selectedExit();
        assertFalse(start);
        assertTrue(exit);
    }
    @Test
    public void numOptionsTest(){
        assertEquals(2,menuModel.getNumOptions());
    }


}
