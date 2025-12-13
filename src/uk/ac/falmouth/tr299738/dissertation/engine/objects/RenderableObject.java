package uk.ac.falmouth.tr299738.dissertation.engine.objects;

import javax.microedition.lcdui.Graphics;

public abstract class RenderableObject 
{	
	public abstract void RenderObject(Graphics graphics);
	public abstract void MoveObject(int newX, int newY);
	public abstract int GetX();
	public abstract int GetY();
	public abstract int GetWidth();
	public abstract int GetHeight();
}
