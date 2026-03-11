package uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;

public class PuzzleTile 
{
	private int number;
	
	private ImageObject imageObject;
	private ImageObject borderObject;
	
	private int gridX;
	private int gridY;
	
	public PuzzleTile(String imageBase, int tileNumber, int startingX, int startingY)
	{
		imageObject = new ImageObject("/images/tilepuzzle/puzzles/" + imageBase + "/" + String.valueOf(tileNumber) + ".jpg", 
				GridConfiguration.CalcualateXPositionForGridCell(startingX), 
				GridConfiguration.CalcualateYPositionForGridCell(startingY));
		borderObject = new ImageObject("/images/tilepuzzle/puzzleborder/" + String.valueOf(tileNumber) + ".png", 
				GridConfiguration.CalcualateXPositionForGridCell(startingX), 
				GridConfiguration.CalcualateYPositionForGridCell(startingY));
		gridX = startingX;
		gridY = startingY;
		number = tileNumber;
	}
	
	public ImageObject GetImageObject()
	{
		return imageObject;
	}
	
	public ImageObject GetBorderObject()
	{
		return borderObject;
	}
	
	public void MoveTile(int newGridX, int newGridY)
	{
		gridX = newGridX;
		gridY = newGridY;
		
		imageObject.MoveObject(GridConfiguration.CalcualateXPositionForGridCell(newGridX),
				GridConfiguration.CalcualateYPositionForGridCell(newGridY));
		borderObject.MoveObject(GridConfiguration.CalcualateXPositionForGridCell(newGridX),
				GridConfiguration.CalcualateYPositionForGridCell(newGridY));
	}
	
	public int GetGridX()
	{
		return gridX;
	}
	
	public int GetGridY()
	{
		return gridY;
	}
	
	public int GetTileNumber()
	{
		return number;
	}
}
