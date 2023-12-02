package Pong.model.elements;

public class InvertPower implements PowerStrategy<PaddleModel>{
    @Override
    public void applyPower(PaddleModel paddleModel) {
        paddleModel.setInvert(true);
    }
}
