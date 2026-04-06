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
	
	TextObject linesText;
	TextObject timeText;
 	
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
		timeText.UpdateText(String.valueOf((System.currentTimeMillis() / 1000) - startingTime));
		
		if (System.currentTimeMillis() > timeOfLastMoveHorizontal + KEYPRESS_HORIZONTAL_INTERVAL
				&& directionInput[1] != 0)
		{
			MoveShapeHorizontal(directionInput[1]);
			timeOfLastMoveHorizontal = System.currentTimeMillis();
			updateDisplay = true;
		}
		
		if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_CONFIRM) || mainGameCanvas.IsKeyPressed(Keycodes.KEY_5))
		{
			if (!rotatedLastFrame)
			{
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
	
	public void MoveShapeHorizontal(int cellChange)
	{
		boolean moveShape = true;
		
		for (int i = 0; i < currentShape.length; i ++)
		{
			if (currentShape[i].gridCellX + cellChange >= GridConfiguration.GRID_WIDTH_CELLS ||
					currentShape[i].gridCellX + cellChange < 0)
			{
				moveShape = false;
				break;
			}
			else
			{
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
		
		if (moveShape)
		{
			MoveShape(cellChange, 0);
		}
	}
	
	public void MoveShape(int movementX, int movementY)
	{
		for (int i = 0; i < currentShape.length; i++)
		{
			gameGrid[currentShape[i].gridCellY][currentShape[i].gridCellX] = null;
		}
		for (int i = 0; i < currentShape.length; i++)
		{
			gameGrid[currentShape[i].gridCellY + movementY][currentShape[i].gridCellX + movementX] = currentShape[i];
			currentShape[i].MoveCell(currentShape[i].gridCellX + movementX, currentShape[i].gridCellY + movementY);
		}
	}
	
	public BlockTile[] CreateShape()
	{
		BlockTile[] shape = new BlockTile[4];
		int[][] shapeConfiguration = shapeStartingConfigurations[random.nextInt(shapeStartingConfigurations.length)];
		String blockSpriteImage = blockSpriteImages[random.nextInt(blockSpriteImages.length)];
		for (int i = 0; i < 4; i++)
		{
			shape[i] = new BlockTile(currentShapeId + 1, blockSpriteImage, shapeConfiguration[i][1], shapeConfiguration[i][0], 
					shapeConfiguration[i][1] - shapeConfiguration[0][1], shapeConfiguration[i][0] - shapeConfiguration[0][0]);
		}
		return shape;
	}
	
	private void AddNewShapeToGrid(BlockTile[] shapeToAdd)
	{
		currentShapeId++;
		boolean failGame = false;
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
		
		if (failGame)
		{
			isGameRunning = false;
			timer.cancel();
			renderArray.AddItem(new TextObject("Game Failed", textColour, gameFont, 0, 300));
			mainGameCanvas.UpdateDisplay(renderArray.GetArray(), 0x000000, false);
		}
		else
		{
			currentShape = shapeToAdd;
			timeOfLastMoveDown = System.currentTimeMillis();
			timeOfLastMoveHorizontal = System.currentTimeMillis();
		}
	}
	
	private void RotateCurrentShape()
	{
		int centreX = currentShape[0].gridCellX;
		int centreY = currentShape[0].gridCellY;
		
		int[] rotatedXValues = new int[4];
		int[] rotatedYValues = new int[4];
		
		boolean canRotate = true;
		
		for (int i = 0; i < currentShape.length; i++)
		{
			rotatedXValues[i] = currentShape[i].CalculateRotatedRelativeX(ROTATE_ANGLE) + centreX;
			rotatedYValues[i] = currentShape[i].CalculateRotatedRelativeY(ROTATE_ANGLE) + centreY;
			if (rotatedXValues[i] < 0 || rotatedXValues[i] >= GridConfiguration.GRID_WIDTH_CELLS
					|| rotatedYValues[i] < 0 || rotatedYValues[i] >= GridConfiguration.GRID_HEIGHT_CELLS)
			{
				canRotate = false;
				break;
			}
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
			for (int i = 0; i < currentShape.length; i++)
			{
				gameGrid[currentShape[i].gridCellY][currentShape[i].gridCellX] = null;
			}
			for (int i = 0; i < currentShape.length; i++)
			{
				currentShape[i].MoveCell(rotatedXValues[i], rotatedYValues[i]);
				currentShape[i].UpdateRotationRelative(rotatedXValues[i] - centreX, rotatedYValues[i] - centreY);
				gameGrid[rotatedYValues[i]][rotatedXValues[i]] = currentShape[i];
				
			}
		}
	}
	
	private void LandShape()
	{
		currentShape = new BlockTile[0];
		ClearCompletedLines();
	}
	
	private void ClearCompletedLines()
	{
		boolean gridRequiresMoving = false;
		int[] lineMovementAmount = new int[GridConfiguration.GRID_HEIGHT_CELLS];
		int maxLineMovement = 0;
		
		for (int y = 0; y < GridConfiguration.GRID_HEIGHT_CELLS; y++)
		{
			boolean completedLine = true;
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
		completedLines += lineMovementAmount[0];
		linesText.UpdateText(String.valueOf(completedLines));
		if (gridRequiresMoving)
		{
			for (int i = 0; i < GridConfiguration.GRID_HEIGHT_CELLS; i++)
			{
				int gridIndex = GridConfiguration.GRID_HEIGHT_CELLS - i - 1;
				if (lineMovementAmount[gridIndex] != 0)
				{
					gameGrid[gridIndex + lineMovementAmount[gridIndex]] = gameGrid[gridIndex];
					gameGrid[gridIndex] = new BlockTile[GridConfiguration.GRID_WIDTH_CELLS];
					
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
