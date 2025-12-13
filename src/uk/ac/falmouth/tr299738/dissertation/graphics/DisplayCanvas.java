package uk.ac.falmouth.tr299738.dissertation.graphics;

import javax.microedition.lcdui.game.GameCanvas;
import javax.microedition.lcdui.Graphics;

public class DisplayCanvas extends GameCanvas
{
	private Graphics graphics = getGraphics();
	
	public DisplayCanvas(boolean suppressKeyEvents) {
		super(suppressKeyEvents);
		// TODO Auto-generated constructor stub
	}
	
	public void UpdateDisplay()
	{
		graphics.setColor(0x234623);
		graphics.fillRect(0, 0, getWidth(), getHeight());
		flushGraphics();
	}

}
