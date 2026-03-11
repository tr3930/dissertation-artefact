package uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle;

import java.util.Random;

import uk.ac.falmouth.tr299738.dissertation.engine.canvas.CanvasRenderableArray;
import uk.ac.falmouth.tr299738.dissertation.engine.canvas.MainGameCanvas;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;

public class SlidePuzzleGameMain implements Runnable
{
	private boolean isRunning = true;
	CanvasRenderableArray renderArray;
	MainGameCanvas mainGameCanvas;
	
	PuzzleTile[][] tileGrid = new PuzzleTile[4][4];
	
	Random random = new Random();
	
	public SlidePuzzleGameMain(MainGameCanvas canvas)
	{
		renderArray = new CanvasRenderableArray();
		renderArray.AddItem(new ImageObject("/images/tilepuzzle/bg.png", 0, 0));
		SetupTileGrid("lake");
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
		int[] tileNumbers = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
		for (int y = 0; y < tileGrid.length; y++)
		{
			for (int x = 0; x < tileGrid[y].length; x++)
			{
				boolean individualTileNumber = false;
				while (!individualTileNumber)
				{
					individualTileNumber = true;
					tileNumbers[y * tileGrid.length + x] = random.nextInt(tileGrid.length * tileGrid[0].length);
					for (int i = 0; i < y * tileGrid.length + x; i++)
					{
						if (tileNumbers[i] == tileNumbers[y * tileGrid.length + x])
						{
							individualTileNumber = false;
						}
					}
				}
				
				tileGrid[y][x] = new PuzzleTile(puzzleName, tileNumbers[y * tileGrid.length + x], x * 55 + 10, y * 55 + 10);
				renderArray.AddItem(tileGrid[y][x].GetImageObject());
				renderArray.AddItem(tileGrid[y][x].GetBorderObject());
			}
		}
	}
}
