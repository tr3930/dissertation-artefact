package uk.ac.falmouth.tr299738.dissertation.graphics;

import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.lcdui.Graphics;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.*;

//This is the main display canvas. It contains functions to abstract the rendering of each frame so that it does not
//need to be handled in the game logic
public class DisplayCanvas extends GameCanvas
{
	private Graphics graphics = getGraphics();
	
	public DisplayCanvas(boolean suppressKeyEvents) {
		super(suppressKeyEvents);
		// TODO Auto-generated constructor stub
	}
	
	public void UpdateDisplay(RenderableObject[] objects)
	{
		graphics.setColor(0x234623);
		graphics.fillRect(0, 0, getWidth(), getHeight());
		for (int i = 0; i < objects.length; i++)
		{
			objects[i].RenderObject(graphics);
		}
		flushGraphics();
	}

}
