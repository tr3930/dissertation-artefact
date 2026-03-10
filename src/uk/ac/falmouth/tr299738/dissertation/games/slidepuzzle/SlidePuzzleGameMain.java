package uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle;

import uk.ac.falmouth.tr299738.dissertation.engine.canvas.CanvasRenderableArray;
import uk.ac.falmouth.tr299738.dissertation.engine.canvas.MainGameCanvas;

public class SlidePuzzleGameMain implements Runnable
{
	private boolean isRunning = true;
	CanvasRenderableArray renderArray;
	MainGameCanvas mainGameCanvas;
	
	PuzzleTile puzzleTile = new PuzzleTile("starfish", 1);
	
	public SlidePuzzleGameMain(MainGameCanvas canvas)
	{
		renderArray = new CanvasRenderableArray();
		renderArray.AddItem(puzzleTile.GetImageObject());
	}
	
	public void run() 
	{
		while (isRunning)
		{
			mainGameCanvas.UpdateDisplay(renderArray.GetArray(), 0x000000);
		}
	}
}
