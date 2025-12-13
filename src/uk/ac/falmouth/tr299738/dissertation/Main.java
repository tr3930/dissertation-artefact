package uk.ac.falmouth.tr299738.dissertation;

import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;
import javax.microedition.midlet.MIDletStateChangeException;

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
		displayCanvas.UpdateDisplay();
		display.setCurrent(displayCanvas);
	}
	
}
