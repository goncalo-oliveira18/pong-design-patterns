package Pong.controller.menu;

import Pong.GUI.GUI;
import Pong.Game;
import Pong.model.command.menu.*;
import Pong.model.menu.GameLengthMenuModel;
import Pong.model.menu.InstructionModel;
import Pong.model.menu.MainMenuModel;
import Pong.model.menu.WinnerModel;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;

public class MenuControllerTest {
    private MenuController mainMenuController;
    private MainMenuModel mainMenuModel;
    private MenuController instructionController;
    private InstructionModel instructionModel;
    private MenuController winnerController;
    private WinnerModel winnerModel;
    private GameLengthMenuController gameLengthMenuController;
    private GameLengthMenuModel gameLengthMenuModel;
    private Game game;
    private KeyStroke key;

    @BeforeEach
    public void setUp(){
        game=mock(Game.class);
        mainMenuModel=spy(new MainMenuModel(game));
        mainMenuController=new MainMenuController(mainMenuModel);
        instructionModel=mock(InstructionModel.class);
        instructionController=new InstructionController(instructionModel);
        winnerModel=spy(new WinnerModel(game));
        winnerController=new WinnerController(winnerModel);
        gameLengthMenuModel=spy(new GameLengthMenuModel(game));
        gameLengthMenuController=new GameLengthMenuController(gameLengthMenuModel);
        key=mock(KeyStroke.class);



    }
    @Test
    public void moveUp_DownTwo(){
        instructionController.moveUpTwo();
        verify(instructionModel,Mockito.times(0)).setNextOption();
        verify(instructionModel,Mockito.times(1)).setPreviousOption();
        reset(instructionModel);
        instructionController.moveDownTwo();
        verify(instructionModel,Mockito.times(0)).setPreviousOption();
        verify(instructionModel, Mockito.times(1)).setNextOption();
    }
    @Test
    public void enterCaseTest(){
        when(mainMenuModel.getCurrentOption()).thenReturn(1);
        mainMenuController.enterCase();
        verify(mainMenuModel,Mockito.times(1)).getOption(mainMenuModel.getCurrentOption());
        assertTrue(mainMenuController.selectedMenuCommand instanceof InstructionsCommand);
        reset(mainMenuModel);
        when(mainMenuModel.getCurrentOption()).thenReturn(0);
        mainMenuController.enterCase();
        assertTrue(mainMenuController.selectedMenuCommand instanceof StartCommand);
        reset(mainMenuModel);
        when(mainMenuModel.getCurrentOption()).thenReturn(2);
        mainMenuController.enterCase();

        assertTrue(mainMenuController.selectedMenuCommand instanceof ExitCommand);
        when(winnerModel.getCurrentOption()).thenReturn(0);
        winnerController.enterCase();
        verify(winnerModel,Mockito.times(1)).getOption(winnerModel.getCurrentOption());
        assertTrue(winnerController.selectedMenuCommand instanceof PlayAgainCommand);
        reset(winnerModel);
        when(winnerModel.getCurrentOption()).thenReturn(1);
        winnerController.enterCase();
        assertTrue(winnerController.selectedMenuCommand instanceof ReturnMenuCommand);


        when(gameLengthMenuModel.getCurrentOption()).thenReturn(1);
        gameLengthMenuController.enterCase();
        verify(gameLengthMenuModel,Mockito.times(1)).getOption(gameLengthMenuModel.getCurrentOption());
        assertTrue(gameLengthMenuController.selectedMenuCommand instanceof MediumGameCommand);
        reset(gameLengthMenuModel);
        when(gameLengthMenuModel.getCurrentOption()).thenReturn(0);
        gameLengthMenuController.enterCase();
        verify(gameLengthMenuModel,Mockito.times(1)).getOption(gameLengthMenuModel.getCurrentOption());
        assertTrue(gameLengthMenuController.selectedMenuCommand instanceof ShortGameCommand);
        reset(gameLengthMenuModel);
        when(gameLengthMenuModel.getCurrentOption()).thenReturn(2);
        gameLengthMenuController.enterCase();
        assertTrue(gameLengthMenuController.selectedMenuCommand instanceof LongGameCommand);




    }
    @Test
    public void keyPressedTest(){
        MenuController mainMenuControllerSpy=spy(mainMenuController);
        when(key.getKeyType()).thenReturn(KeyType.ArrowUp);
        doNothing().when(mainMenuControllerSpy).moveUpTwo();
        mainMenuControllerSpy.keyPressed(key);
        verify(mainMenuControllerSpy,times(1)).moveUpTwo();
        verify(mainMenuControllerSpy,times(0)).moveDownTwo();
        verify(mainMenuControllerSpy,times(0)).enterCase();

        reset(mainMenuControllerSpy);
        when(key.getKeyType()).thenReturn(KeyType.ArrowDown);
        doNothing().when(mainMenuControllerSpy).moveDownTwo();
        mainMenuControllerSpy.keyPressed(key);
        verify(mainMenuControllerSpy,times(0)).moveUpTwo();
        verify(mainMenuControllerSpy,times(1)).moveDownTwo();
        verify(mainMenuControllerSpy,times(0)).enterCase();

        reset(mainMenuControllerSpy);
        when(key.getKeyType()).thenReturn(KeyType.Enter);
        doNothing().when(mainMenuControllerSpy).enterCase();
        mainMenuControllerSpy.keyPressed(key);
        verify(mainMenuControllerSpy,times(0)).moveUpTwo();
        verify(mainMenuControllerSpy,times(0)).moveDownTwo();
        verify(mainMenuControllerSpy,times(1)).enterCase();

        reset(mainMenuControllerSpy);
        when(key.getKeyType()).thenReturn(KeyType.Backspace);
        verify(mainMenuControllerSpy,times(0)).moveUpTwo();
        verify(mainMenuControllerSpy,times(0)).moveDownTwo();
        verify(mainMenuControllerSpy,times(0)).enterCase();

    }

    @Test
    public void executeTestNoException() throws IOException, FontFormatException {
        MenuCommand menuCommand = mock(MenuCommand.class);
        GUI gui = mock(GUI.class);
        mainMenuController.selectedMenuCommand = menuCommand;
        try{
            mainMenuController.execute(game, gui);
        }catch (RuntimeException e){
            fail();
        }
        verify(menuCommand, times(1)).execute();
    }
    @Test
    public void executeTestIOException() throws IOException, FontFormatException {
        boolean exceptionThrown = false;
        MenuCommand menuCommandIOException = mock(MenuCommand.class);
        doThrow(IOException.class).when(menuCommandIOException).execute();
        GUI gui = mock(GUI.class);
        mainMenuController.selectedMenuCommand = menuCommandIOException;
        try{
            mainMenuController.execute(game, gui);
        }catch (RuntimeException e){
            exceptionThrown = true;
        }
        verify(menuCommandIOException, times(1)).execute();
        assertTrue(exceptionThrown);
    }
    @Test
    public void executeTestFontFormatException() throws IOException, FontFormatException {
        boolean exceptionThrown = false;
        MenuCommand menuCommandFontFormatException = mock(MenuCommand.class);
        doThrow(FontFormatException.class).when(menuCommandFontFormatException).execute();
        GUI gui = mock(GUI.class);
        mainMenuController.selectedMenuCommand = menuCommandFontFormatException;
        try{
            mainMenuController.execute(game, gui);
        }catch (RuntimeException e){
            exceptionThrown = true;
        }
        verify(menuCommandFontFormatException, times(1)).execute();
        assertTrue(exceptionThrown);
    }


}

