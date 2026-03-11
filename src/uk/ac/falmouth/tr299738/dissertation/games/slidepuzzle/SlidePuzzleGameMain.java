package uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle;

import uk.ac.falmouth.tr299738.dissertation.engine.canvas.CanvasRenderableArray;
import uk.ac.falmouth.tr299738.dissertation.engine.canvas.MainGameCanvas;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;

public class SlidePuzzleGameMain implements Runnable
{
	private boolean isRunning = true;
	CanvasRenderableArray renderArray;
	MainGameCanvas mainGameCanvas;
	
	PuzzleTile puzzleTile = new PuzzleTile("starfish", 1);
	
	public SlidePuzzleGameMain(MainGameCanvas canvas)
	{
		renderArray = new CanvasRenderableArray();
		renderArray.AddItem(new ImageObject("/images/tilepuzzle/bg.png", 0, 0));
		renderArray.AddItem(puzzleTile.GetImageObject());
		renderArray.AddItem(puzzleTile.GetBorderObject());
		
		mainGameCanvas = canvas;
	}
	
	public void run() 
	{
		while (isRunning)
		{
			mainGameCanvas.UpdateDisplay(renderArray.GetArray(), 0x000000);
		}
	}
}
