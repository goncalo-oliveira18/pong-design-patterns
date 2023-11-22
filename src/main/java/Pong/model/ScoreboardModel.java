package Pong.model;

public class ScoreboardModel extends Model{
    private int score1=0;
    private int score2=0;
    public ScoreboardModel(){
    }
    public void score1(){
        score1++;
    }
    public void score2(){
        score2++;
    }
}
