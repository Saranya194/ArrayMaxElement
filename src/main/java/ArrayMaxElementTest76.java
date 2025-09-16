import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ArrayMaxElementTest76 {
	
	@Test
	public void testcase176()
	{
		int a[]= {1,2,3,4,5};
		Assertions.assertEquals(5, ArrayMaxElement.arrayMaxElement(a));
	}
	@Test
	public void testcase276()
	{
		int a[]= {-1,-2,-3,-4,-5};
		Assertions.assertEquals(-1, ArrayMaxElement.arrayMaxElement(a));
	}
	
}
