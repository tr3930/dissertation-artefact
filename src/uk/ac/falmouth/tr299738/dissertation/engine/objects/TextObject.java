package uk.ac.falmouth.tr299738.dissertation.engine.objects;

import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

//A renderable object for text
public class TextObject extends RenderableObject
{
	private String text;
	private int textColour;
	private Font font;
	
	private int xPosition;
	private int yPosition;
	
	public TextObject(String initialText, int startingTextColour, Font startingFont, int startingX, int startingY)
	{
		text = initialText;
		textColour = startingTextColour;
		font = startingFont;
		
		xPosition = startingX;
		yPosition = startingY;
	}
	
	public void RenderObject(Graphics graphics) 
	{
		graphics.setColor(textColour);
		graphics.setFont(font);
		graphics.drawString(text, xPosition, yPosition, 0);
	}

	public void MoveObject(int newX, int newY) 
	{
		xPosition = newX;
		yPosition = newY;
	}

	public int GetX() 
	{
		return xPosition;
	}

	public int GetY() 
	{
		return yPosition;
	}

	public int GetWidth() {
		return font.stringWidth(text);
	}

	public int GetHeight() {
		return font.getHeight();
	}
	
	public void UpdateText(String newText)
	{
		text = newText;
	}
}
