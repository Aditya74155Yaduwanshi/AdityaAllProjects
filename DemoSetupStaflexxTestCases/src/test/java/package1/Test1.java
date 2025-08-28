package package1;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
//@Listeners(HtmlReportListener.class)
@Listeners(GroupedHtmlReportListener.class)
public class Test1  {
	@Test
	public void t1() {
		System.out.println("t1 adi");
		System.out.println(1/0);
	}
	@Test
	public void t2() {
		System.out.println("t2 adi");
	}
	@Test
	public void t3() {
		System.out.println("t3 adi");
	}
	@Test
	public void t4() {
		System.out.println("t4 adi");
	}

	
	   @Test
	    public void testPass() {
	        System.out.println("✅ testPass: This test will PASS.");
	        Assert.assertTrue(true);  // Always passes
	    }

	    @Test
	    public void testFail() {
	        System.out.println("❌ testFail: This test will FAIL.");
	        Assert.assertEquals(1, 2, "Expected 1 to equal 2");  // Always fails
	    }

	    @Test
	    public void testSkip() {
	        System.out.println("⏭️ testSkip: This test will be SKIPPED.");
	        throw new SkipException("Skipping this test intentionally");
	    }
}
