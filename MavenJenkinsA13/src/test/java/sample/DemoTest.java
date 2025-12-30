package sample;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DemoTest {
	@Test
	public void case2() {
		Reporter.log("This is case2", true);
	}

}
