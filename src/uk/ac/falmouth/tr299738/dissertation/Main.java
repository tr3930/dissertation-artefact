package uk.ac.falmouth.tr299738.dissertation;

import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;
import javax.microedition.midlet.MIDletStateChangeException;

import uk.ac.falmouth.tr299738.dissertation.engine.canvas.*;
import uk.ac.falmouth.tr299738.dissertation.games.fallingblock.FallingBlockGameMain;
import uk.ac.falmouth.tr299738.dissertation.games.slidepuzzle.SlidePuzzleGameMain;
import uk.ac.falmouth.tr299738.dissertation.games.test.TestGame;

public class Main extends MIDlet
{
	private static MainGameCanvas displayCanvas;
	
	protected void destroyApp(boolean arg0) throws MIDletStateChangeException {
		
	}

	protected void pauseApp() {
		
	}

	protected void startApp() throws MIDletStateChangeException {
		displayCanvas = new MainGameCanvas(false);
		Display display = Display.getDisplay(this);
		display.setCurrent(displayCanvas);
		
		//FallingBlockGameMain fallingBlockGame = new FallingBlockGameMain(displayCanvas);
		//fallingBlockGame.run();
		
		SlidePuzzleGameMain slidePuzzleGame = new SlidePuzzleGameMain(displayCanvas);
		slidePuzzleGame.run();
	}
	
}