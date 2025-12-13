package uk.ac.falmouth.tr299738.dissertation.engine.objects;

import javax.microedition.lcdui.Graphics;

public abstract class RenderableObject 
{
	private float xPosition;
	private float yPosition;
	
	private float width;
	private float height;
	
	public abstract void RenderObject(Graphics graphics);
	
	
}
