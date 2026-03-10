package uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;

public class PuzzleTile 
{
	private ImageObject imageObject;
	
	public PuzzleTile(String imageBase, int tileNumber)
	{
		imageObject = new ImageObject("/images/tilepuzzle/puzzles/" + imageBase + "/" + String.valueOf(tileNumber) + ".jpg", 0, 0);
	}
	
	public ImageObject GetImageObject()
	{
		return imageObject;
	}
}
