package Pong.model.command.menu;

import java.awt.*;
import java.io.IOException;

public class NullCommand extends MenuCommand {

    public NullCommand() {
    }

    @Override
    public String getText() {
        return "";
    }

    @Override
    public void execute() throws IOException, FontFormatException {
    }
}
