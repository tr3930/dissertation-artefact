package uk.ac.falmouth.tr299738.dissertation.engine.input;

public class Keycodes 
{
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
	
	public static int ConvertRawCanvasKeycode(int keyCode)
	{
		if (keyCode >= 48 && keyCode <= 57)
		{
			return keyCode - 48;
		}
		
		if (keyCode <= -1 && keyCode >= -5)
		{
			return keyCode + 17;
		}
		
		if (keyCode == 35)
		{
			return KEY_POUND;
		}
		
		if (keyCode == 42)
		{
			return KEY_STAR;
		}
		
		return -1;
	}
}
