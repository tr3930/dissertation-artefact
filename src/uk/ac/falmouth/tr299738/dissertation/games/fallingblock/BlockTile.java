package uk.ac.falmouth.tr299738.dissertation.games.fallingblock;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.SpriteObject;

public class BlockTile 
{
	
	private int shapeId;
	private SpriteObject spriteObject;
	
	public int gridCellX;
	public int gridCellY;
	
	private int relativeOriginX;
	private int relativeOriginY;
	
	public BlockTile(int newShapeId, String tileImageName, int startingX, int startingY, int originX, int originY)
	{
		spriteObject = new SpriteObject("/images/fallingblock/blocks/" + tileImageName, 
				GridConfiguration.GRID_START_X + startingX * GridConfiguration.TILE_WIDTH_PIXELS, 
				GridConfiguration.GRID_START_Y + startingY * GridConfiguration.TILE_HEIGHT_PIXELS);
		shapeId = newShapeId;
		gridCellX = startingX;
		gridCellY = startingY;
		relativeOriginX = originX;
		relativeOriginY = originY;
	}
	
	public int GetShapeId()
	{
		return shapeId;
	}
	
	public void MoveCell(int newCellX, int newCellY)
	{
		gridCellX = newCellX;
		gridCellY = newCellY;
		
		spriteObject.MoveObject(GridConfiguration.CalcualateXPositionForGridCell(gridCellX),
				GridConfiguration.CalcualateYPositionForGridCell(gridCellY));
	}
	
	public int GetRelativeOriginX()
	{
		return relativeOriginX;
	}
	
	public int GetRelativeOriginY()
	{
		return relativeOriginY;
	}
	
	public SpriteObject GetSpriteObject()
	{
		return spriteObject;
	}
	
	
	//Rotations use the equations outlined at: https://academo.org/demos/rotation-about-point/
	public int CalculateRotatedRelativeX(double angle)
	{
		angle = Math.toRadians(angle);
		return ((int)((double)relativeOriginX * Math.cos(angle)) - (int)((double)relativeOriginY * Math.sin(angle)));
	}
	
	public int CalculateRotatedRelativeY(double angle)
	{
		angle = Math.toRadians(angle);
		return ((int)((double)relativeOriginY * Math.cos(angle)) + (int)((double)relativeOriginX * Math.sin(angle)));
	}
	
	public void UpdateRotationRelative(int newX, int newY)
	{
		relativeOriginX = newX;
		relativeOriginY = newY;
	}
}
