package uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle;

import java.util.Random;

import javax.microedition.lcdui.Font;

import uk.ac.falmouth.tr299738.dissertation.engine.canvas.CanvasRenderableArray;
import uk.ac.falmouth.tr299738.dissertation.engine.canvas.MainGameCanvas;
import uk.ac.falmouth.tr299738.dissertation.engine.input.Keycodes;
import uk.ac.falmouth.tr299738.dissertation.engine.input.KeypressReceiver;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.RenderableObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.TextObject;

public class SlidePuzzleGameMain implements Runnable, KeypressReceiver
{
	private boolean isRunning = true;
	CanvasRenderableArray renderArray;
	MainGameCanvas mainGameCanvas;
	
	PuzzleTile[][] tileGrid = new PuzzleTile[GridConfiguration.GRID_HEIGHT_CELLS][GridConfiguration.GRID_WIDTH_CELLS];
	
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
	
	String deselectedImage = "/images/tilepuzzle/select/select1.png";
	String selectedImage = "/images/tilepuzzle/select/select2.png";
	
	String[] images = {"starfish", "lake", "seagull", "aurora"};
	
	String image;
	
	Font textFont = Font.getFont(Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_MEDIUM);
	
	public SlidePuzzleGameMain(MainGameCanvas canvas)
	{
		renderArray = new CanvasRenderableArray();
		renderArray.AddItem(new ImageObject("/images/tilepuzzle/bg.png", 0, 0));
		image = images[random.nextInt(images.length)];
		SetupTileGrid(image);
		renderArray.AddItem(new ImageObject("/images/tilepuzzle/puzzleexamples/" + image + ".jpg", 160, 240));
		renderArray.AddItem(new TextObject("Completed Image:", 0xFFFFFF, textFont, 10, 240));
		selectorObject = new ImageObject("/images/tilepuzzle/select/select1.png", CalculateTilePosition(0), CalculateTilePosition(0));
		renderArray.AddItem(selectorObject);
		mainGameCanvas = canvas;
	}
	
	public void run() 
	{
		mainGameCanvas.UpdateDisplay(renderArray.GetArray(), 0x000000, false);
		KeypressReceiver receiver = this;
		mainGameCanvas.SetKeypressReceiver(receiver);
	}
	
	//Return an integer array of the current direcetional movement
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
	
	//Calculate tile position on screen
	public int CalculateTilePosition(int gridPosition)
	{
		return gridPosition * tileHeight + gridStartingOffset;
	}
	
	public void SetupTileGrid(String puzzleName)
	{
		int[] tileNumbers = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
		for (int y = 0; y < GridConfiguration.GRID_HEIGHT_CELLS; y++)
		{
			for (int x = 0; x < tileGrid[y].length; x++)
			{
				boolean individualTileNumber = false;
				while (!individualTileNumber)
				{
					individualTileNumber = true;
					tileNumbers[y * GridConfiguration.GRID_HEIGHT_CELLS + x] = random.nextInt(GridConfiguration.GRID_HEIGHT_CELLS * GridConfiguration.GRID_WIDTH_CELLS);
					for (int i = 0; i < y * GridConfiguration.GRID_HEIGHT_CELLS + x; i++)
					{
						if (tileNumbers[i] == tileNumbers[y * GridConfiguration.GRID_HEIGHT_CELLS + x])
						{
							individualTileNumber = false;
						}
					}
				}
				
				tileGrid[y][x] = new PuzzleTile(puzzleName, tileNumbers[y * GridConfiguration.GRID_HEIGHT_CELLS + x], x, y);
				renderArray.AddItem(tileGrid[y][x].GetImageObject());
				//renderArray.AddItem(tileGrid[y][x].GetBorderObject());
			}
		}
	}
	
	public void MoveSelector(int[] input)
	{
		if (isRunning)
		{
			int oldSelectorX = selectorX;
			int oldSelectorY = selectorY;
			selectorX += input[1];

			//Horizontal grid bounds checking
			if (selectorX >= GridConfiguration.GRID_WIDTH_CELLS)
			{
				selectorX = GridConfiguration.GRID_WIDTH_CELLS - 1;
			}
			else if (selectorX < 0)
			{
				selectorX = 0;
			}
			
			//Vertical grid bounds checking
			selectorY -= input[0];
			if (selectorY >= GridConfiguration.GRID_HEIGHT_CELLS)
			{
				selectorY = GridConfiguration.GRID_HEIGHT_CELLS - 1;
			}
			else if (selectorY < 0)
			{
				selectorY = 0;
			}

			//Move selector object
			selectorObject.MoveObject(CalculateTilePosition(selectorX), CalculateTilePosition(selectorY));

			//Update display with moved objects
			RenderableObject[] objects = {tileGrid[oldSelectorY][oldSelectorX].GetImageObject(), selectorObject};
			mainGameCanvas.UpdateDisplay(objects, 0x000000, false);
		}
	}
	
	private void ActivateSelector()
	{
		if (isRunning)
		{
			//If selector not active
			if (selectedTile == null)
			{
				selectedTile = tileGrid[selectorY][selectorX];
				selectorObject.ReplaceImage(selectedImage);
				RenderableObject[] objects = {selectorObject};
				mainGameCanvas.UpdateDisplay(objects, 0x000000, false);
			}
			//If selector active
			else
			{
				//Swap the selected tile and the current tile
				selectorObject.ReplaceImage(deselectedImage);
				SwapTiles();
				//Check for puzzle completion
				if (CheckForCompletion())
				{
					isRunning = false;
					mainGameCanvas.DisableKeypressReceiver();
					renderArray.RemoveItem(selectorObject);
					renderArray.AddItem(new TextObject("Puzzle Complete", 0xFFFFFF, textFont, 0, 300));
					mainGameCanvas.UpdateDisplay(renderArray.GetArray(), 0x000000, false);
				}
			}
		}
	}
	
	private void SwapTiles()
	{
		RenderableObject[] objects = {tileGrid[selectorY][selectorX].GetImageObject(), selectedTile.GetImageObject(), selectorObject};
		
		//Swap the tile object's positions
		tileGrid[selectorY][selectorX].MoveTile(selectedTile.GetGridX(), selectedTile.GetGridY());
		tileGrid[selectedTile.GetGridY()][selectedTile.GetGridX()] = tileGrid[selectorY][selectorX];
		selectedTile.MoveTile(selectorX, selectorY);
		tileGrid[selectorY][selectorX] = selectedTile;

		//Update display with new tile positions
		mainGameCanvas.UpdateDisplay(objects, 0x000000, false);
		selectedTile = null; //Deselect tile
	}
	
	private boolean CheckForCompletion()
	{
		int currentIndex = 0;
		boolean isComplete = true;
		//Check to see if every tile is in order
		for (int y = 0; y < GridConfiguration.GRID_HEIGHT_CELLS; y++)
		{
			for(int x = 0; x < GridConfiguration.GRID_WIDTH_CELLS; x++)
			{
				if (tileGrid[y][x].GetTileNumber() != currentIndex)
				{
					isComplete = false;
				}
				currentIndex++;
			}
		}
		return isComplete;
	}

	public void KeyPress(int keyCode) 
	{
		//Input handling
		if (keyCode == Keycodes.KEY_UP || keyCode == Keycodes.KEY_2)
		{
			int[] input = {1, 0};
			MoveSelector(input);
		}
		else if (keyCode == Keycodes.KEY_DOWN || keyCode == Keycodes.KEY_8)
		{
			int[] input = {-1, 0};
			MoveSelector(input);
		}
		else if (keyCode == Keycodes.KEY_LEFT || keyCode == Keycodes.KEY_4)
		{
			int[] input = {0, -1};
			MoveSelector(input);
		}
		else if (keyCode == Keycodes.KEY_RIGHT || keyCode == Keycodes.KEY_6)
		{
			int[] input = {0, 1};
			MoveSelector(input);
		}
		else if (keyCode == Keycodes.KEY_CONFIRM || keyCode == Keycodes.KEY_5)
		{
			ActivateSelector();
		}
	}

	public void KeyRelease(int keyCode) 
	{
		// TODO Auto-generated method stub
		
	}
}
