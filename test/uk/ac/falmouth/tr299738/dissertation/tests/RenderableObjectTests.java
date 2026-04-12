package uk.ac.falmouth.tr299738.dissertation.tests;

import javax.microedition.lcdui.Font;

import j2meunit.framework.*;
import uk.ac.falmouth.tr299738.dissertation.*;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.ImageObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.RenderableObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.SpriteObject;
import uk.ac.falmouth.tr299738.dissertation.engine.objects.TextObject;

public class RenderableObjectTests extends TestCase
{
	public RenderableObjectTests()
	{
		super();
	}
	
	public RenderableObjectTests(String testName)
	{
		super(testName);
	}
	
	public RenderableObjectTests(String testName, TestMethod testMethod)
	{
		super(testName, testMethod);
	}
	
	public Test suite() //Set up test suite
	{
		TestSuite suite = new TestSuite();
		suite.addTest(new RenderableObjectTests("Image Object Start Positioning", 
				new TestMethod()
		{
			public void run(TestCase testCase)
			{
				((RenderableObjectTests)testCase).TestImageObjectStartPositioning();
			}
		}));
		suite.addTest(new RenderableObjectTests("Text Object Start Positioning", 
				new TestMethod()
		{
			public void run(TestCase testCase)
			{
				((RenderableObjectTests)testCase).TestTextObjectStartPositioning();
			}
		}));
		suite.addTest(new RenderableObjectTests("Sprite Object Start Positioning", 
				new TestMethod()
		{
			public void run(TestCase testCase)
			{
				((RenderableObjectTests)testCase).TestSpriteObjectStartPositioning();
			}
		}));
		suite.addTest(new RenderableObjectTests("Image Object Movement", 
				new TestMethod()
		{
			public void run(TestCase testCase)
			{
				((RenderableObjectTests)testCase).TestImageObjectMove();
			}
		}));
		suite.addTest(new RenderableObjectTests("Text Object Movement", 
				new TestMethod()
		{
			public void run(TestCase testCase)
			{
				((RenderableObjectTests)testCase).TestTextObjectMove();
			}
		}));
		suite.addTest(new RenderableObjectTests("Sprite Object Movement", 
				new TestMethod()
		{
			public void run(TestCase testCase)
			{
				((RenderableObjectTests)testCase).TestSpriteObjectMove();
			}
		}));
		return suite;
	}
	
	public void TestImageObjectStartPositioning() //Testing ImageObject positioning
	{
		RenderableObject testImageObject = new ImageObject("/images/tilepuzzle/puzzleexamples/lake.png", 43, 189);
		assertTrue(testImageObject.GetX() == 43);
		assertTrue(testImageObject.GetY() == 189);
	}
	
	public void TestTextObjectStartPositioning() //Testing TextObject start positioning
	{
		RenderableObject testTextObject = new TextObject("Hi, I need some example text for this unit test", 0xFFFFFF, 
				Font.getFont(Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_MEDIUM), 23, 76);
		assertTrue(testTextObject.GetX() == 23);
		assertTrue(testTextObject.GetY() == 76);
	}
	
	public void TestSpriteObjectStartPositioning() //Testing SpriteObject start positioning
	{
		RenderableObject testSpriteObject = new SpriteObject("/images/tilepuzzle/puzzleexamples/lake.png", 43, 189);
		assertTrue(testSpriteObject.GetX() == 43);
		assertTrue(testSpriteObject.GetY() == 189);
	}
	
	public void TestImageObjectMove() //Testing ImageObject movement
	{
		RenderableObject testImageObject = new ImageObject("/images/tilepuzzle/puzzleexamples/lake.png", 43, 189);
		testImageObject.MoveObject(39, 39);
		assertTrue(testImageObject.GetX() == 39);
		assertTrue(testImageObject.GetY() == 39);
	}
	
	public void TestTextObjectMove() //Testing TextObject movement
	{
		RenderableObject testTextObject = new TextObject("Hi, I need some example text for this unit test", 0xFFFFFF, 
				Font.getFont(Font.FACE_SYSTEM, Font.STYLE_PLAIN, Font.SIZE_MEDIUM), 23, 76);
		testTextObject.MoveObject(39, 39);
		assertTrue(testTextObject.GetX() == 39);
		assertTrue(testTextObject.GetY() == 39);
	}
	
	public void TestSpriteObjectMove() //Testing SpriteObject movement
	{
		RenderableObject testSpriteObject = new SpriteObject("/images/tilepuzzle/puzzleexamples/lake.png", 43, 189);
		testSpriteObject.MoveObject(39, 39);
		assertTrue(testSpriteObject.GetX() == 39);
		assertTrue(testSpriteObject.GetY() == 39);
	}

}
