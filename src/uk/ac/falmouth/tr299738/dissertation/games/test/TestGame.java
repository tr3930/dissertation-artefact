package uk.ac.falmouth.tr299738.dissertation.games.test;

import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

import uk.ac.falmouth.tr299738.dissertation.engine.graphics.DisplayCanvas;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.RenderableObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.SpriteObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.TextObject;

public class TestGame implements Runnable
{	
	DisplayCanvas displayCanvas;
	SpriteObject testObject = new SpriteObject("/test_sprite.png", 0, 0);
	TextObject testText = new TextObject("This is a test", 0xFFFFFF, 
			Font.getFont(Font.FACE_SYSTEM, Font.STYLE_BOLD, Font.SIZE_LARGE), 0, 0);
	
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
			
			RenderableObject[] objects = {testObject, testText};
			displayCanvas.UpdateDisplay(objects, 0xa4adff);
		}
	}

}
