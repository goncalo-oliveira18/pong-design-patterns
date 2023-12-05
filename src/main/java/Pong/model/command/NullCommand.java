package Pong.model.command;

import java.awt.*;
import java.io.IOException;

public class NullCommand extends Command{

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
