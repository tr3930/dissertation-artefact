package uk.ac.falmouth.tr299738.dissertation.engine.input;

//Class to process the conversion of keycodes from the standard Java ME canvas keycodes to
//custom keycodes that are sequential so that they can be stored in an array
public class Keycodes 
{
	//Keycode consts
	public static final int KEY_0 = 0;
	public static final int KEY_1 = 1;
	public static final int KEY_2 = 2;
	public static final int KEY_3 = 3;
	public static final int KEY_4 = 4;
	public static final int KEY_5 = 5;
	public static final int KEY_6 = 6;
	public static final int KEY_7 = 7;
	public static final int KEY_8 = 8;
	public static final int KEY_9 = 9;
	public static final int KEY_POUND = 10;
	public static final int KEY_STAR = 11;
	public static final int KEY_CONFIRM = 12;
	public static final int KEY_RIGHT = 13;
	public static final int KEY_LEFT = 14;
	public static final int KEY_DOWN = 15;
	public static final int KEY_UP = 16;
	
	
	public Keycodes()
	{
		
	}
	
	//Function to convert between
	public static int ConvertRawCanvasKeycode(int keyCode)
	{
		//Number keys (48-57 -> 0-9)
		if (keyCode >= 48 && keyCode <= 57)
		{
			return keyCode - 48;
		}
		
		//D-pad keys and confirm button (-5--1 -> 12-16)
		if (keyCode <= -1 && keyCode >= -5)
		{
			return keyCode + 17;
		}
		
		//# key (35 -> 10)
		if (keyCode == 35)
		{
			return KEY_POUND;
		}
		
		//* key (42 -> 11)
		if (keyCode == 42)
		{
			return KEY_STAR;
		}
		
		//Unknown key
		return -1;
	}
}
