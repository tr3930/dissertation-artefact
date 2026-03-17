package uk.ac.falmouth.tr299738.dissertation.mainmenu;

import javax.microedition.lcdui.Font;

import uk.ac.falmouth.tr299738.dissertation.engine.canvas.MainGameCanvas;
import uk.ac.falmouth.tr299738.dissertation.engine.input.Keycodes;
import uk.ac.falmouth.tr299738.dissertation.engine.input.KeypressReceiver;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.RenderableObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.TextObject;
import uk.ac.falmouth.tr299738.dissertation.games.fallingblock.FallingBlockGameMain;
import uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle.SlidePuzzleGameMain;

public class MainMenu implements KeypressReceiver
{
	MainGameCanvas mainGameCanvas;
	RenderableObject[] renderableObjects;
	private boolean isRunning = true;
	
	public MainMenu(MainGameCanvas canvas)
	{
		mainGameCanvas = canvas;
		renderableObjects = new RenderableObject[]
		{
			new TextObject("Press 1 for falling block", 0xFFFFFF, Font.getFont(Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_LARGE), 0, 0),
			new TextObject("Press 2 for tile puzzle", 0xFFFFFF, Font.getFont(Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_LARGE), 0, 15),
		};
		mainGameCanvas.SetKeypressReceiver(this);
		mainGameCanvas.UpdateDisplay(renderableObjects, 0x283178, true);
	}

	public void KeyPress(int keyCode) 
	{
		if (keyCode == Keycodes.KEY_1)
		{
			FallingBlockGameMain fallingBlockGame = new FallingBlockGameMain(mainGameCanvas);
			fallingBlockGame.run();
		}
		else if (keyCode == Keycodes.KEY_2)
		{
			SlidePuzzleGameMain slidePuzzleGame = new SlidePuzzleGameMain(mainGameCanvas);
			slidePuzzleGame.run();
		}
		
	}

	public void KeyRelease(int keyCode) 
	{
		// TODO Auto-generated method stub
		
	}
}
