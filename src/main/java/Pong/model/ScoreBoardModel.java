package Pong.model;

public class ScoreBoardModel extends Model{
    private int score1=0;
    private int score2=0;
    public ScoreBoardModel(){
    }
    public void increaseScore1(){
        score1++;
    }
    public void increaseScore2(){
        score2++;
    }
}
