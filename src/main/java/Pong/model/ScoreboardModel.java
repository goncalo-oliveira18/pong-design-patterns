package Pong.model;

public class ScoreboardModel extends Model{
    private int score1=0;
    private int score2=0;
    public ScoreboardModel(){
    }
    public void increaseScore1(){
        score1++;
    }
    public void increaseScore2(){
        score2++;
    }
}
