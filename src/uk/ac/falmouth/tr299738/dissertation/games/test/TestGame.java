package uk.ac.falmouth.tr299738.dissertation.games.test;

import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

import uk.ac.falmouth.tr299738.dissertation.engine.canvas.MainGameCanvas;
import uk.ac.falmouth.tr299738.dissertation.engine.input.Keycodes;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.RenderableObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.SpriteObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.TextObject;

//A test game for quickly testing new engine functionalities
public class TestGame implements Runnable
{	
	MainGameCanvas mainGameCanvas;
	SpriteObject testObject = new SpriteObject("/test_sprite.png", 0, 0);
	ImageObject testUI = new ImageObject("/testui.png", 0, 0);
	TextObject testText = new TextObject("This is a test", 0xFFFFFF, 
			Font.getFont(Font.FACE_SYSTEM, Font.STYLE_BOLD, Font.SIZE_LARGE), 0, 0);
	
	public TestGame(MainGameCanvas canvas)
	{
		mainGameCanvas = canvas;
	}
	
	public void run() 
	{
		boolean isGameRunning = true;
		while (isGameRunning)
		{
			int newX = testObject.GetX();
			int newY = testObject.GetY();
			if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_UP))
			{
				newY--;
			}
			if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_DOWN))
			{
				newY++;
			}
			if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_LEFT))
			{
				newX--;
			}
			if (mainGameCanvas.IsKeyPressed(Keycodes.KEY_RIGHT))
			{
				newX++;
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
			
			RenderableObject[] objects = {testObject, testText, testUI};
			mainGameCanvas.UpdateDisplay(objects, 0xa4adff, true);
		}
	}

}
