package uk.ac.falmouth.tr299738.dissertation.engine.objects;

import java.io.IOException;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.lcdui.game.Sprite;

//Renderable object for sprites
public class SpriteObject extends RenderableObject
{
	private Sprite sprite;
	private Image spriteImage;
	
	public SpriteObject(String imagePath, int startingX, int startingY)
	{
		try
		{
			spriteImage = Image.createImage(imagePath);
			sprite = new Sprite(spriteImage);
			sprite.setRefPixelPosition(startingX, startingY);
		}
		catch (IOException exception)
		{
			System.out.println("Could not find image: " + imagePath);
		}
	}
	
	public void RenderObject(Graphics graphics)
	{
		sprite.paint(graphics);
	}

	public void MoveObject(int newX, int newY) 
	{
		sprite.setRefPixelPosition(newX, newY);
	}

	public int GetX() 
	{
		return sprite.getRefPixelX();
	}

	public int GetY() 
	{
		return sprite.getRefPixelY();
	}

	public int GetWidth() 
	{
		return spriteImage.getWidth();
	}

	public int GetHeight() 
	{
		return spriteImage.getHeight();
	}
}
