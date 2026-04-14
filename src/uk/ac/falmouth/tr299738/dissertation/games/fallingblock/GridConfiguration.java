package uk.ac.falmouth.tr299738.dissertation.games.fallingblock;

//Constant configuration values for falling block game grid
public class GridConfiguration 
{
	public static final int GRID_WIDTH_CELLS = 10;
	public static final int GRID_HEIGHT_CELLS = 16;
	
	public static final int GRID_START_X = 3;
	public static final int GRID_START_Y = 3;
	
	public static final int TILE_WIDTH_PIXELS = 16;
	public static final int TILE_HEIGHT_PIXELS = 16;
	
	public static int CalcualateXPositionForGridCell(int cellX)
	{
		return GRID_START_X + TILE_WIDTH_PIXELS * cellX;
	}
	
	public static int CalcualateYPositionForGridCell(int cellY)
	{
		return GRID_START_Y + TILE_WIDTH_PIXELS * cellY;
	}
}
