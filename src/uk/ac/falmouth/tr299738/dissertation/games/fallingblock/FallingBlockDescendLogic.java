package uk.ac.falmouth.tr299738.dissertation.games.fallingblock;

import java.util.TimerTask;

//Timer class to call back to falling block game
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
