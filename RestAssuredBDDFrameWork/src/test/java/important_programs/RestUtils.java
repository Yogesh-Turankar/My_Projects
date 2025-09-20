package important_programs;

import org.apache.commons.lang3.RandomStringUtils;

public class RestUtils {	//Data created for post request
	
	public static String name() {
		String generatedName = RandomStringUtils.randomAlphabetic(4);
		return("John"+generatedName);
	}
	
	public static String Job() {
		String generatedName = RandomStringUtils.randomAlphabetic(8);
		return generatedName;
	}
	
	public static String ID() {
		String generatedID = RandomStringUtils.randomNumeric(1);
		return generatedID;
	}

}
