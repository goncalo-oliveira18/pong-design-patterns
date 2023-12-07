package Pong.controller.menu;

import Pong.Game;
import Pong.controller.menu.InstructionController;
import Pong.controller.menu.MainMenuController;
import Pong.controller.menu.MenuController;
import Pong.controller.menu.WinnerController;
import Pong.model.command.*;
import Pong.model.menu.InstructionModel;
import Pong.model.menu.MainMenuModel;
import Pong.model.menu.WinnerModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

    public class MenuControllerTest {
        private MenuController mainMenuController;
        private MainMenuModel mainMenuModel;
        private MenuController instructionController;
        private InstructionModel instructionModel;
        private MenuController winnerController;
        private WinnerModel winnerModel;
        private Game game;

        @BeforeEach
        public void setUp(){
            game=mock(Game.class);
            mainMenuModel=spy(new MainMenuModel(game));
            mainMenuController=new MainMenuController(mainMenuModel);
            instructionModel=mock(InstructionModel.class);
            instructionController=new InstructionController(instructionModel);
            winnerModel=spy(new WinnerModel(game));
            winnerController=new WinnerController(winnerModel);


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
            assertTrue(mainMenuController.selectedCommand instanceof InstructionsCommand);
            reset(mainMenuModel);
            when(mainMenuModel.getCurrentOption()).thenReturn(0);
            mainMenuController.enterCase();
            assertTrue(mainMenuController.selectedCommand instanceof StartCommand);
            reset(mainMenuModel);
            when(mainMenuModel.getCurrentOption()).thenReturn(2);
            mainMenuController.enterCase();
            assertTrue(mainMenuController.selectedCommand instanceof ExitCommand);
            when(winnerModel.getCurrentOption()).thenReturn(0);
            winnerController.enterCase();
            verify(winnerModel,Mockito.times(1)).getOption(winnerModel.getCurrentOption());
            assertTrue(winnerController.selectedCommand instanceof PlayAgainCommand);
            reset(winnerModel);
            when(winnerModel.getCurrentOption()).thenReturn(1);
            winnerController.enterCase();
            assertTrue(winnerController.selectedCommand instanceof ReturnMenuCommand);



        }


    }

