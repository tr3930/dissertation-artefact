package uk.ac.falmouth.tr299738.dissertation.games.fallingblock;

import java.util.TimerTask;

public class FallingBlockDescendLogic extends TimerTask
{
	FallingBlockGameMain fallingBlockGame;
	
	public FallingBlockDescendLogic(FallingBlockGameMain game)
	{
		fallingBlockGame = game;
	}
	
	public void run() 
	{
		fallingBlockGame.GameIteration();
	}

}
