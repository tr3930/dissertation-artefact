package uk.ac.falmouth.tr299738.dissertation.games.fallingblock;

import java.util.Date;
import java.util.Timer;
import java.util.Vector;
import java.util.Random;

import javax.microedition.lcdui.Font;

import uk.ac.falmouth.tr299738.dissertation.engine.canvas.CanvasRenderableArray;
import uk.ac.falmouth.tr299738.dissertation.engine.canvas.MainGameCanvas;
import uk.ac.falmouth.tr299738.dissertation.engine.input.Keycodes;
import uk.ac.falmouth.tr299738.dissertation.engine.input.KeypressReceiver;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.*;

//This class is the mainloop for the falling block game inspired by tetris
public class FallingBlockGameMain
{
	MainGameCanvas mainGameCanvas;
	
	
	public FallingBlockGameMain(MainGameCanvas canvas)
	{
		mainGameCanvas = canvas;
		linesText = new TextObject("0", textColour, gameFont, 170, 16);
		timeText = new TextObject("0", textColour, gameFont, 170, 53);
		renderArray = new CanvasRenderableArray();
		//Add background UI elements to canvas renderable array
		renderArray.AddItem(new ImageObject("/images/fallingblock/bg.png", 0, 0));
		renderArray.AddItem(new TextObject("Lines:", 0xFFFFFF, gameFont, 170, 3));
		renderArray.AddItem(new TextObject("Time:", 0xFFFFFF, gameFont, 170, 40));
		renderArray.AddItem(linesText);
		renderArray.AddItem(timeText);
		random = new Random();
		mainGameCanvas.DisableKeypressReceiver();
		timer.schedule(descend, 0, 1);
	}
	
	String[] blockSpriteImages = {"block.png", "block_2.png", "block_3.png", "block_4.png", "block_5.png"};
	
	//Starting grid co-ordinates for each shape type. This game uses the standard tetris shapes
	int[][][] shapeStartingConfigurations = {{{0,4},{0,5},{1,4},{1,5}}, //Square
			{{0,4},{0,3},{0,5},{0,6}}, //Line
			{{1,4},{1,3},{1,5},{0,5}}, //L-Shape
			{{1,4},{1,3},{0,3},{1,5}}, //Backwards L-Shape
			{{1,4},{1,3},{1,5},{0,4}}, //T-Shape
			{{0,4},{0,3},{1,4},{1,5}}}; //S-Shape
	
	//This represents the grid the game will be played on
	//Each cell contains a number representing the piece it contains
	//0 is empty, anything else represents a piece of a certain colour
	BlockTile[][] gameGrid = new BlockTile[GridConfiguration.GRID_HEIGHT_CELLS][GridConfiguration.GRID_WIDTH_CELLS];
	
	//Contains the coordinates in the game grid that the current shape occupies
	BlockTile[] currentShape = new BlockTile[0];
	int currentShapeId;
	
	//UI text objects for cleared lines and time played
	TextObject linesText;
	TextObject timeText;
 	
	//Defining text peoperties
	Font gameFont = Font.getFont(Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_MEDIUM);
	int textColour = 0xFFFFFF;
	
	CanvasRenderableArray renderArray;
	
	long timeOfLastMoveDown;
	long timeOfLastMoveHorizontal;
	
	long startingTime = System.currentTimeMillis() / 1000;
	
	int completedLines = 0;
	
	Random random;
	
	boolean isGameRunning = true;
	
	private final int STANDARD_DESCEND_INTERVAL = 1000;
	private final int KEYPRESS_MOVE_INTERVAL = 50;
	private final int KEYPRESS_HORIZONTAL_INTERVAL = 100;
	
	private final int ROTATE_ANGLE = 90;
	
	boolean rotatedLastFrame = false;
	
	Timer timer = new Timer();
	FallingBlockDescendLogic descend = new FallingBlockDescendLogic(this);
	
	
	public void GameIteration()
	{
		int[] directionInput = CheckDirectionalInput();
		boolean updateDisplay = false;

		//Update time played text
		timeText.UpdateText(String.valueOf((System.currentTimeMillis() / 1000) - startingTime));
		
		//Check for horizontal input and if the time since last horizontal is abov the minimum threshold
		if (System.currentTimeMillis() > timeOfLastMoveHorizontal + KEYPRESS_HORIZONTAL_INTERVAL
				&& directionInput[1] != 0)
		{
			//Horizontal movement
			MoveShapeHorizontal(directionInput[1]);
			timeOfLastMoveHorizontal = System.currentTimeMillis();
			updateDisplay = true;
		}
		
		if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_CONFIRM) || mainGameCanvas.IsKeyPressed(Keycodes.KEY_5))
		{
			if (!rotatedLastFrame)
			{
				//Shape rotation
				RotateCurrentShape();
				rotatedLastFrame = true;
				updateDisplay = true;
			}			
		}
		else
		{
			rotatedLastFrame = false;
		}
		
		//Move shape down if the time since the last descent has passed a set interval
		if (System.currentTimeMillis() > timeOfLastMoveDown + STANDARD_DESCEND_INTERVAL 
				|| (System.currentTimeMillis() > timeOfLastMoveDown + KEYPRESS_MOVE_INTERVAL 
						&& directionInput[0] < 0))
		{
			timeOfLastMoveDown = System.currentTimeMillis();
			DescendShape();

			//Check if the current shape has been cleared, if so create a new shape
			if (currentShape.length == 0)
			{
				AddNewShapeToGrid(CreateShape());
				for (int i = 0; i < currentShape.length; i++)
				{
					renderArray.AddItem(currentShape[i].GetSpriteObject());
				}
			}
			updateDisplay = true;
		}
		//Render a frame if a change in the display has occurred
		if (updateDisplay)
		{
			mainGameCanvas.UpdateDisplay(renderArray.GetArray(), 0xffffff, true);
		}
	}
	
	//Checks which direction keys have been pressed. Uses UP, DOWN, LEFT, RIGHT and 3, 9, 4, 6 keys
	public int[] CheckDirectionalInput()
	{
		int[] directionalInput = {0, 0};
		if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_DOWN) || mainGameCanvas.IsKeyPressed(Keycodes.KEY_8))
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
	
	//Handles the moving down of a shape
	private void DescendShape()
	{
		boolean landShape = false; //Will be set to true if the shape cannot
		//move down any further
		
		for (int i = 0; i < currentShape.length; i++)
		{
			if (currentShape[i].gridCellY + 1 < gameGrid.length) //Check if the shape has reached the bottom
			{
				if (gameGrid[currentShape[i].gridCellY + 1][currentShape[i].gridCellX] != null) //Check of there is an obstacle
				{
					if (gameGrid[currentShape[i].gridCellY + 1][currentShape[i].gridCellX].GetShapeId() != currentShapeId)
					{
						landShape = true;
					}
				}
			}
			else
			{
				landShape = true;
			}
		}
		
		if (landShape)
		{
			LandShape();
		}
		else
		{
			MoveShape(0, 1);
		}
		
	}
	
	//Handles horizontal movement of shapes
	public void MoveShapeHorizontal(int cellChange)
	{
		boolean moveShape = true;
		
		for (int i = 0; i < currentShape.length; i ++)
		{
			//Out of grid bounds check
			if (currentShape[i].gridCellX + cellChange >= GridConfiguration.GRID_WIDTH_CELLS ||
					currentShape[i].gridCellX + cellChange < 0)
			{
				moveShape = false;
				break;
			}
			else
			{
				//Check for collision with another shape
				if (gameGrid[currentShape[i].gridCellY][currentShape[i].gridCellX + cellChange] != null)
				{
					if (gameGrid[currentShape[i].gridCellY][currentShape[i].gridCellX + cellChange].GetShapeId() != currentShapeId)
					{
						moveShape = false;
						break;
					}
				}
			}
		}
		
		//Move the shape
		if (moveShape)
		{
			MoveShape(cellChange, 0);
		}
	}
	
	public void MoveShape(int movementX, int movementY)
	{
		//Chear the shape from the grid
		for (int i = 0; i < currentShape.length; i++)
		{
			gameGrid[currentShape[i].gridCellY][currentShape[i].gridCellX] = null;
		}
		//Place the shape in it's new grid position
		for (int i = 0; i < currentShape.length; i++)
		{
			gameGrid[currentShape[i].gridCellY + movementY][currentShape[i].gridCellX + movementX] = currentShape[i];
			currentShape[i].MoveCell(currentShape[i].gridCellX + movementX, currentShape[i].gridCellY + movementY);
		}
	}
	
	//Creating a shape
	public BlockTile[] CreateShape()
	{
		BlockTile[] shape = new BlockTile[4];
		int[][] shapeConfiguration = shapeStartingConfigurations[random.nextInt(shapeStartingConfigurations.length)]; //Select shape
		String blockSpriteImage = blockSpriteImages[random.nextInt(blockSpriteImages.length)]; //Select random shape colour
		//Create block tiles
		for (int i = 0; i < 4; i++)
		{
			shape[i] = new BlockTile(currentShapeId + 1, blockSpriteImage, shapeConfiguration[i][1], shapeConfiguration[i][0], 
					shapeConfiguration[i][1] - shapeConfiguration[0][1], shapeConfiguration[i][0] - shapeConfiguration[0][0]);
		}
		return shape;
	}
	
	//Add a new shape to the game grid
	private void AddNewShapeToGrid(BlockTile[] shapeToAdd)
	{
		currentShapeId++;
		boolean failGame = false;

		//Check if the shape collides with another
		for (int i = 0; i < shapeToAdd.length; i++)
		{
			if (gameGrid[shapeToAdd[i].gridCellY][shapeToAdd[i].gridCellX] != null)
			{
				failGame = true;
			}
			else
			{
				gameGrid[shapeToAdd[i].gridCellY][shapeToAdd[i].gridCellX] = shapeToAdd[i];
			}
		}
		
		//End the game if a collision has been detected
		if (failGame)
		{
			isGameRunning = false;
			timer.cancel();
			renderArray.AddItem(new TextObject("Game Failed", textColour, gameFont, 0, 300));
			mainGameCanvas.UpdateDisplay(renderArray.GetArray(), 0x000000, false);
		}
		else //Add the shape to the grid
		{
			currentShape = shapeToAdd;
			timeOfLastMoveDown = System.currentTimeMillis();
			timeOfLastMoveHorizontal = System.currentTimeMillis();
		}
	}
	
	private void RotateCurrentShape()
	{
		//Get shape centre position
		int centreX = currentShape[0].gridCellX;
		int centreY = currentShape[0].gridCellY;
		
		//Arrays to store new X and Y for shapes
		int[] rotatedXValues = new int[4];
		int[] rotatedYValues = new int[4];
		
		boolean canRotate = true;
		
		for (int i = 0; i < currentShape.length; i++)
		{
			//Calculate new X and Y values
			rotatedXValues[i] = currentShape[i].CalculateRotatedRelativeX(ROTATE_ANGLE) + centreX;
			rotatedYValues[i] = currentShape[i].CalculateRotatedRelativeY(ROTATE_ANGLE) + centreY;
			//Grid Bounds checking
			if (rotatedXValues[i] < 0 || rotatedXValues[i] >= GridConfiguration.GRID_WIDTH_CELLS
					|| rotatedYValues[i] < 0 || rotatedYValues[i] >= GridConfiguration.GRID_HEIGHT_CELLS)
			{
				canRotate = false;
				break;
			}
			//Shape collision checking
			if (gameGrid[rotatedYValues[i]][rotatedXValues[i]] != null)
			{
				if (gameGrid[rotatedYValues[i]][rotatedXValues[i]].GetShapeId() != currentShapeId)
				{
					canRotate = false;
					break;
				}
			}
		}
		
		if (canRotate)
		{
			//Clear current shape in grid
			for (int i = 0; i < currentShape.length; i++)
			{
				gameGrid[currentShape[i].gridCellY][currentShape[i].gridCellX] = null;
			}
			//Move shape tiles
			for (int i = 0; i < currentShape.length; i++)
			{
				currentShape[i].MoveCell(rotatedXValues[i], rotatedYValues[i]);
				currentShape[i].UpdateRotationRelative(rotatedXValues[i] - centreX, rotatedYValues[i] - centreY);
				gameGrid[rotatedYValues[i]][rotatedXValues[i]] = currentShape[i];
				
			}
		}
	}
	
	//Shape landing
	private void LandShape()
	{
		currentShape = new BlockTile[0]; //Clear currentshape
		ClearCompletedLines();
	}
	
	private void ClearCompletedLines()
	{
		boolean gridRequiresMoving = false;
		int[] lineMovementAmount = new int[GridConfiguration.GRID_HEIGHT_CELLS];
		int maxLineMovement = 0;
		
		//Calculating the amount of cells each line needs to move by
		for (int y = 0; y < GridConfiguration.GRID_HEIGHT_CELLS; y++)
		{
			boolean completedLine = true;
			//Check for empty grid cells
			for (int x = 0; x < GridConfiguration.GRID_WIDTH_CELLS; x++)
			{
				if (gameGrid[y][x] == null)
				{
					completedLine = false;
				}
			}
			if (completedLine)
			{
				gridRequiresMoving = true;
				//Increase the movement amount for every above line
				for (int i = 0; i < y; i++)
				{
					lineMovementAmount[i]++;
				}
				for (int x = 0; x < GridConfiguration.GRID_WIDTH_CELLS; x++)
				{
					renderArray.RemoveItem(gameGrid[y][x].GetSpriteObject());
				}
				gameGrid[y] = new BlockTile[GridConfiguration.GRID_WIDTH_CELLS];
			}
		}
		completedLines += lineMovementAmount[0]; //Increment completed lines counter
		linesText.UpdateText(String.valueOf(completedLines));
		if (gridRequiresMoving)
		{
			for (int i = 0; i < GridConfiguration.GRID_HEIGHT_CELLS; i++)
			{
				int gridIndex = GridConfiguration.GRID_HEIGHT_CELLS - i - 1;
				//Move grid lines
				if (lineMovementAmount[gridIndex] != 0)
				{
					gameGrid[gridIndex + lineMovementAmount[gridIndex]] = gameGrid[gridIndex]; //move line to new location
					gameGrid[gridIndex] = new BlockTile[GridConfiguration.GRID_WIDTH_CELLS]; //clear old location
					
					//Move each block tile in the line
					for (int x = 0; x < GridConfiguration.GRID_WIDTH_CELLS; x++)
					{
						if (gameGrid[gridIndex + lineMovementAmount[gridIndex]][x] != null)
						{
							gameGrid[gridIndex + lineMovementAmount[gridIndex]][x].MoveCell(x, gridIndex + lineMovementAmount[gridIndex]);
						}
					}
				}
			}
			
		}
	}
	
	public void MoveShapeDown()
	{
		timeOfLastMoveDown = System.currentTimeMillis();
		DescendShape();
		if (currentShape.length == 0)
		{
			AddNewShapeToGrid(CreateShape());
			for (int i = 0; i < currentShape.length; i++)
			{
				renderArray.AddItem(currentShape[i].GetSpriteObject());
			}
		}
	}
	
	
	
}
