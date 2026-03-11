package uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle;

public class GridConfiguration 
{
	public static final int GRID_WIDTH_CELLS = 4;
	public static final int GRID_HEIGHT_CELLS = 4;
	
	public static final int GRID_START_X = 10;
	public static final int GRID_START_Y = 10;
	
	public static final int TILE_WIDTH_PIXELS = 55;
	public static final int TILE_HEIGHT_PIXELS = 55;
	
	public static int CalcualateXPositionForGridCell(int cellX)
	{
		return GRID_START_X + TILE_WIDTH_PIXELS * cellX;
	}
	
	public static int CalcualateYPositionForGridCell(int cellY)
	{
		return GRID_START_Y + TILE_WIDTH_PIXELS * cellY;
	}
}
