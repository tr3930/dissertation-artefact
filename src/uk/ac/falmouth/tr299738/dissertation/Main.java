package uk.ac.falmouth.tr299738.dissertation;

import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;
import javax.microedition.midlet.MIDletStateChangeException;

import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.RenderableObject;
import uk.ac.falmouth.tr299738.dissertation.games.test.TestGame;
import uk.ac.falmouth.tr299738.dissertation.graphics.*;

public class Main extends MIDlet
{
	private static DisplayCanvas displayCanvas;
	
	protected void destroyApp(boolean arg0) throws MIDletStateChangeException {
		
	}

	protected void pauseApp() {
		
	}

	protected void startApp() throws MIDletStateChangeException {
		displayCanvas = new DisplayCanvas(false);
		Display display = Display.getDisplay(this);
		display.setCurrent(displayCanvas);
		
		TestGame testGame = new TestGame(displayCanvas);
		testGame.run();
	}
	
}
