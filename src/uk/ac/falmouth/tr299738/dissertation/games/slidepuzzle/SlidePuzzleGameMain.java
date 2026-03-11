package uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle;

import java.util.Random;

import uk.ac.falmouth.tr299738.dissertation.engine.canvas.CanvasRenderableArray;
import uk.ac.falmouth.tr299738.dissertation.engine.canvas.MainGameCanvas;
import uk.ac.falmouth.tr299738.dissertation.engine.input.Keycodes;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;

public class SlidePuzzleGameMain implements Runnable
{
	private boolean isRunning = true;
	CanvasRenderableArray renderArray;
	MainGameCanvas mainGameCanvas;
	
	PuzzleTile[][] tileGrid = new PuzzleTile[4][4];
	
	Random random = new Random();
	
	PuzzleTile selectedTile;
	
	int selectorX = 0;
	int selectorY = 0;
	
	int gridStartingOffset = 10;
	int tileHeight = 55;
	
	ImageObject selectorObject;
	
	long timeOfLastSelectorMove = 0;
	boolean wasMovementInputProvidedLastFrame = false;
	boolean wasSelectInputProvidedLastFrame = false;
	
	public SlidePuzzleGameMain(MainGameCanvas canvas)
	{
		renderArray = new CanvasRenderableArray();
		renderArray.AddItem(new ImageObject("/images/tilepuzzle/bg.png", 0, 0));
		SetupTileGrid("lake");
		selectorObject = new ImageObject("/images/tilepuzzle/select/select1.png", CalculateTilePosition(0), CalculateTilePosition(0));
		renderArray.AddItem(selectorObject);
		mainGameCanvas = canvas;
	}
	
	public void run() 
	{
		while (isRunning)
		{
			int[] input = CheckDirectionalInput();
			if (input[0] != 0 || input[1] != 0) //Selector movement
			{
				if (!wasMovementInputProvidedLastFrame)
				{
					MoveSelector(input);
				}
				wasMovementInputProvidedLastFrame = true;
			}
			else
			{
				wasMovementInputProvidedLastFrame = false;
			}
			
			boolean selectInput = mainGameCanvas.IsKeyPressed(Keycodes.KEY_CONFIRM);
			if (selectInput)
			{
				if (!wasSelectInputProvidedLastFrame)
				{
					
				}
			}
			else
			{
				wasSelectInputProvidedLastFrame = false;
			}
			
			mainGameCanvas.UpdateDisplay(renderArray.GetArray(), 0x000000);
		}
	}
	
	private int[] CheckDirectionalInput()
	{
		int[] directionalInput = {0, 0};
		if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_DOWN) || mainGameCanvas.IsKeyPressed(Keycodes.KEY_9))
		{
			directionalInput[0] -= 1;
		}
		
		if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_UP) || mainGameCanvas.IsKeyPressed(Keycodes.KEY_3))
		{
			directionalInput[0] += 1;
		}
		
		if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_LEFT) || mainGameCanvas.IsKeyPressed(Keycodes.KEY_4))
		{
			directionalInput[1] -= 1;
		}
		
		if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_RIGHT) || mainGameCanvas.IsKeyPressed(Keycodes.KEY_6))
		{
			directionalInput[1] += 1;
		}
		return directionalInput;
	}
	
	public int CalculateTilePosition(int gridPosition) 
	{
		return gridPosition * tileHeight + gridStartingOffset;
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
				
				tileGrid[y][x] = new PuzzleTile(puzzleName, tileNumbers[y * tileGrid.length + x], CalculateTilePosition(x), CalculateTilePosition(y));
				renderArray.AddItem(tileGrid[y][x].GetImageObject());
				renderArray.AddItem(tileGrid[y][x].GetBorderObject());
			}
		}
	}
	
	public void MoveSelector(int[] input)
	{
		selectorX += input[1];
		if (selectorX >= tileGrid[0].length)
		{
			selectorX = tileGrid[0].length - 1;
		}
		else if (selectorX < 0)
		{
			selectorX = 0;
		}
		
		selectorY -= input[0];
		if (selectorY >= tileGrid.length)
		{
			selectorY = tileGrid.length - 1;
		}
		else if (selectorY < 0)
		{
			selectorY = 0;
		}
		
		selectorObject.MoveObject(CalculateTilePosition(selectorX), CalculateTilePosition(selectorY));
	}
	
	
}
