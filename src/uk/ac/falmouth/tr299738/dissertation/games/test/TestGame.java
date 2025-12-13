package uk.ac.falmouth.tr299738.dissertation.games.test;

import javax.microedition.lcdui.Display;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.RenderableObject;
import uk.ac.falmouth.tr299738.dissertation.graphics.DisplayCanvas;

public class TestGame implements Runnable
{
	DisplayCanvas displayCanvas;
	ImageObject testObject = new ImageObject("/test_sprite.png", 0, 0);
	
	public TestGame(DisplayCanvas canvas)
	{
		displayCanvas = canvas;
	}
	
	public void run() 
	{
		boolean isGameRunning = true;
		while (isGameRunning)
		{
			int newX = testObject.GetX() + 1;
			int newY = testObject.GetY() + 1;
			
			if (newX > displayCanvas.getWidth() - 32)
			{
				newX = 0;
			}
			
			if (newY > displayCanvas.getWidth() - 32)
			{
				newY = 0;
			}
			
			testObject.MoveObject(newX, newY);
			
			try 
			{
				Thread.sleep(10);
			} 
			catch (InterruptedException exception) 
			{
				exception.printStackTrace();
			}
			
			RenderableObject[] objects = {testObject};
			displayCanvas.UpdateDisplay(objects);
		}
	}

}
