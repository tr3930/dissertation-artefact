package uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;

public class PuzzleTile 
{
	private ImageObject imageObject;
	private ImageObject borderObject;
	
	public PuzzleTile(String imageBase, int tileNumber, int startingX, int startingY)
	{
		imageObject = new ImageObject("/images/tilepuzzle/puzzles/" + imageBase + "/" + String.valueOf(tileNumber) + ".jpg", startingX, startingY);
		borderObject = new ImageObject("/images/tilepuzzle/puzzleborder/" + String.valueOf(tileNumber) + ".png", startingX, startingY);
	}
	
	public ImageObject GetImageObject()
	{
		return imageObject;
	}
	
	public ImageObject GetBorderObject()
	{
		return borderObject;
	}
}
