package Pong.controller.game.elements;

import Pong.controller.game.CmdControlledInterface;
import Pong.model.command.Command;
import Pong.model.game.CourtModel;

import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public abstract class CmdControlledElement extends ElementController implements CmdControlledInterface {
   protected List<Command> commandList;
   public CmdControlledElement(CourtModel model){
      super(model);
      commandList = new ArrayList<>();
   }
   @Override
   public void executeCommands(){
      while(!commandList.isEmpty()){
         try {
            commandList.get(0).execute();
         } catch (IOException e) {
            throw new RuntimeException(e);
         } catch (FontFormatException e) {
            throw new RuntimeException(e);
         }
         commandList.remove(0);
      }
   }
   @Override
   public void addCommand(Command command){
      commandList.add(command);}

}
