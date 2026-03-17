package uk.ac.falmouth.tr299738.dissertation.engine.canvas;

import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.lcdui.Graphics;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.*;
import uk.ac.falmouth.tr299738.dissertation.engine.input.*;

//The main game canvas which controls both rendering and input.
//Will be used for all game demos
public class MainGameCanvas extends GameCanvas
{
	private Graphics graphics = getGraphics();
	
	private boolean[] pressedKeys = new boolean[17];
	KeypressReceiver keypressReceiver;
	private boolean keypressReceiverEnabled = false;
	
	
	public MainGameCanvas(boolean suppressKeyEvents) 
	{
		super(suppressKeyEvents);
		setFullScreenMode(true);
	}
	
	//Renders a frame when passed a list of renderable objects and a background colour
	public void UpdateDisplay(RenderableObject[] objects, int backgroundColour, boolean clearBackground)
	{
		//Sets the background colour by drawing a rectangle filling the entire canvas
		//Note: every time an object is being drawn that requires a specific graphics colour
		//it will be expected to set that colour itself before it draws it's object
		if (clearBackground)
		{
			graphics.setColor(backgroundColour);
			graphics.fillRect(0, 0, getWidth(), getHeight());
		}
		
		
		//Render each RenderableObject. Renderable objects later in the array bill be
		//rendered on top of those that are earlier in the array.
		for (int i = 0; i < objects.length; i++)
		{
			objects[i].RenderObject(graphics);
		}
		
		flushGraphics();
	}
	
	//Function to check if a key of specified key code is being pressed
	public boolean IsKeyPressed(int keyCode)
	{
		return pressedKeys[keyCode];
	}
	
	//Standard key press detection functions
	protected void keyPressed(int pressedKeyCode)
	{
		pressedKeys[Keycodes.ConvertRawCanvasKeycode(pressedKeyCode)] = true;
		if (keypressReceiver != null && keypressReceiverEnabled)
		{
			keypressReceiver.KeyPress(Keycodes.ConvertRawCanvasKeycode(pressedKeyCode));
		}
	}
	
	protected void keyReleased(int pressedKeyCode)
	{
		pressedKeys[Keycodes.ConvertRawCanvasKeycode(pressedKeyCode)] = false;
		if (keypressReceiver != null && keypressReceiverEnabled)
		{
			keypressReceiver.KeyRelease(Keycodes.ConvertRawCanvasKeycode(pressedKeyCode));
		}
	}
	
	public void SetKeypressReceiver(KeypressReceiver receiver)
	{
		keypressReceiver = receiver;
		keypressReceiverEnabled = true;
	}
	
	public void DisableKeypressReceiver()
	{
		keypressReceiverEnabled = false;
	}
}
