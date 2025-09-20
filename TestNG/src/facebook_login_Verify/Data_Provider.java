package facebook_login_Verify;

import org.testng.annotations.DataProvider;

public class Data_Provider {

	@DataProvider(name="data")
	public static Object[][] TestData() {
		Object data [][]= {{"8329080292","Sandip@123","valid"},{"user2","pass2","invalid"},{"user3","pass3","invalid"}};
		return data;
	}
	
	
}
