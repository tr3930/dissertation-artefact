package uk.ac.falmouth.tr299738.dissertation.engine.canvas;

import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.lcdui.Graphics;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.*;

//This is the main display canvas. It contains functions to abstract the rendering of each frame so that it does not
//need to be handled in the game logic
public class MainGameCanvas extends GameCanvas
{
	private Graphics graphics = getGraphics();
	
	public MainGameCanvas(boolean suppressKeyEvents) 
	{
		super(suppressKeyEvents);
		setFullScreenMode(true);
	}
	
	public void UpdateDisplay(RenderableObject[] objects, int backgroundColour)
	{
		graphics.setColor(backgroundColour);
		graphics.fillRect(0, 0, getWidth(), getHeight());
		for (int i = 0; i < objects.length; i++)
		{
			objects[i].RenderObject(graphics);
		}
		flushGraphics();
	}
}
