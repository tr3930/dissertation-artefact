package uk.ac.falmouth.tr299738.dissertation.engine.objects;

import javax.microedition.lcdui.Graphics;

//Base class for all objects that can be rendered on screen
public abstract class RenderableObject 
{	
	//Draw the object onscreen
	public abstract void RenderObject(Graphics graphics);
	//Function to tmove the object
	public abstract void MoveObject(int newX, int newY);
	//Functions to get object position
	public abstract int GetX();
	public abstract int GetY();
	//Functions to get object dimensions
	public abstract int GetWidth();
	public abstract int GetHeight();
}
