package Pong.model.game;

import Pong.model.Model;

public class ScoreBoardModel extends Model {
    private int score1;
    private int score2;
    public ScoreBoardModel(){
        score1 = 0;
        score2 = 0;
    }
    public void increaseScore1(){
        score1++;
    }
    public void increaseScore2(){
        score2++;
    }
    public int getScore1(){
        return score1;
    }
    public int getScore2(){
        return score2;
    }


}
