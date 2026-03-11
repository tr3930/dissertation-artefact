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
	
	PuzzleTile[][] tileGrid = new PuzzleTile[4][4];
	
	public SlidePuzzleGameMain(MainGameCanvas canvas)
	{
		renderArray = new CanvasRenderableArray();
		renderArray.AddItem(new ImageObject("/images/tilepuzzle/bg.png", 0, 0));
		SetupTileGrid("seagull");
		mainGameCanvas = canvas;
	}
	
	public void run() 
	{
		while (isRunning)
		{
			mainGameCanvas.UpdateDisplay(renderArray.GetArray(), 0x000000);
		}
	}
	
	public void SetupTileGrid(String puzzleName)
	{
		for (int y = 0; y < tileGrid.length; y++)
		{
			for (int x = 0; x < tileGrid[y].length; x++)
			{
				tileGrid[y][x] = new PuzzleTile(puzzleName, y*4 + x);
				renderArray.AddItem(tileGrid[y][x].GetImageObject());
				renderArray.AddItem(tileGrid[y][x].GetBorderObject());
			}
		}
	}
}
