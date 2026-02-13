package BeforeTest1;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class2 {
	
	@BeforeTest  //This is executed before every test module in testing.xml file
	public void ClassBefore1() 
	{
		System.out.println("This is executed before every test module1 in testing.xml file");
	}
	
	@Test  //This is called testNG annotation and will declare without main method
	public void ClassTwo()  //Test2
	{
		System.out.println("This is before test2 of class two");
	}
}
