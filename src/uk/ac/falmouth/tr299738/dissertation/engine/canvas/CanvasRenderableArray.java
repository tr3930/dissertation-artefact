package uk.ac.falmouth.tr299738.dissertation.engine.canvas;

import java.util.Vector;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.RenderableObject;

public class CanvasRenderableArray
{
	RenderableObject[] renderableObjects;
	
	public CanvasRenderableArray()
	{
		renderableObjects = new RenderableObject[0];
	}
	
	//As adding or removing an item recreates the array, there will always be an efficiency of o(n)
	//In the future, this data structure should be made more advanced to avoid this
	public void AddItem(RenderableObject item)
	{
		RenderableObject[] newRenderableObjects = new RenderableObject[renderableObjects.length + 1];
		for (int i = 0; i < renderableObjects.length; i++)
		{
			newRenderableObjects[i] = renderableObjects[i];
		}
		newRenderableObjects[renderableObjects.length] = item;
		renderableObjects = newRenderableObjects;
	}
	
	public void RemoveItem(RenderableObject item)
	{
		RenderableObject[] newRenderableObjects = new RenderableObject[renderableObjects.length - 1];
		int positionsToAdd = 0;
		for (int i = 0; i < newRenderableObjects.length; i++)
		{
			if (renderableObjects[i].equals(item))
			{
				positionsToAdd++;
			}
			else
			{
				newRenderableObjects[i] = renderableObjects[i + positionsToAdd];
			}
		}
		renderableObjects = newRenderableObjects;
	}
	
	public RenderableObject[] GetArray()
	{
		return renderableObjects;
	}

}
