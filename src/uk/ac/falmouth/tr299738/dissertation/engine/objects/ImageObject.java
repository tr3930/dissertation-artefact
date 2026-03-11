package uk.ac.falmouth.tr299738.dissertation.engine.objects;

import java.io.IOException;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

//Renderable object for images
public class ImageObject extends RenderableObject
{
	private Image image;
	
	private int xPosition;
	private int yPosition;
	
	private float width;
	private float height;
	
	public ImageObject(String imagePath, int startingX, int startingY)
	{
		try
		{
			image = Image.createImage(imagePath);
		}
		catch (IOException exception)
		{
			System.out.println("Could not find image: " + imagePath);
		}
		xPosition = startingX;
		yPosition = startingY;
	}
	
	public void RenderObject(Graphics graphics)
	{
		graphics.drawImage(image, xPosition, yPosition, 0);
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

	public int GetWidth() 
	{
		return image.getWidth();
	}

	public int GetHeight() 
	{
		// TODO Auto-generated method stub
		return image.getHeight();
	}
	
	public void ReplaceImage(String imagePath)
	{
		try
		{
			image = Image.createImage(imagePath);
		}
		catch (IOException exception)
		{
			System.out.println("Could not find image: " + imagePath);
		}
	}
}
