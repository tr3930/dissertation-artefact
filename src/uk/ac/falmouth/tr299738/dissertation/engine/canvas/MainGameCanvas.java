package uk.ac.falmouth.tr299738.dissertation.engine.canvas;

import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.lcdui.Graphics;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.*;
import uk.ac.falmouth.tr299738.dissertation.engine.input.*;

public class MainGameCanvas extends GameCanvas
{
	private Graphics graphics = getGraphics();
	
	private boolean[] pressedKeys = new boolean[17];
	
	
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
	
	public boolean IsKeyPressed(int keyCode)
	{
		return pressedKeys[keyCode];
	}
	
	protected void keyPressed(int pressedKeyCode)
	{
		pressedKeys[Keycodes.ConvertRawCanvasKeycode(pressedKeyCode)] = true;
	}
	
	protected void keyReleased(int pressedKeyCode)
	{
		pressedKeys[Keycodes.ConvertRawCanvasKeycode(pressedKeyCode)] = false;
	}
}
