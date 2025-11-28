package practes;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HaradTestAssertion {
	@Test
public void softLevel() {
	String actival ="java";
	String expected="JAVA";
	SoftAssert s= new SoftAssert();
	System.out.println("soft assert is stars");
	s.assertEquals(expected, actival);
	System.out.println("soft assert excuation is end");
	s.assertAll();
}
	 @Test
	public void HatdLecel() {
		String actival ="java";
		String expected="JAVA";
		System.out.println("soft assert is stars");
		Assert.assertEquals(actival, expected);
		System.out.println("soft assert excuation is end");
	}
	 
	 public void Softass() {
		 
	 }
}
