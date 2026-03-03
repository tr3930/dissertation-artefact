package uk.ac.falmouth.tr299738.dissertation.games.fallingblock;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.SpriteObject;

public class BlockTile 
{
	
	private int shapeId;
	private SpriteObject spriteObject;
	
	public int gridCellX;
	public int gridCellY;
	
	public BlockTile(int newShapeId, String tileImageName, int startingX, int startingY)
	{
		spriteObject = new SpriteObject("/images/fallingblock/blocks/" + tileImageName, 
				GridConfiguration.GRID_START_X + startingX * GridConfiguration.TILE_WIDTH_PIXELS, 
				GridConfiguration.GRID_START_Y + startingY * GridConfiguration.TILE_HEIGHT_PIXELS);
		shapeId = newShapeId;
		gridCellX = startingX;
		gridCellY = startingY;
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
	
	public SpriteObject GetSpriteObject()
	{
		return spriteObject;
	}
}
