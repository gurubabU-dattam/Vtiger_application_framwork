package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
/**
 * this is the utility properties package
 * @author Gurubabu_dattam
 * @version 30-10-2025
 */

public class PropertiesUtility {
	/**
	 * this is generic method to fetch the properties in properties file 
	 * @param key
	 * @return
	 * @throws IOException
	 */
public String getFromproperties(String key) throws IOException {
	FileInputStream file = new FileInputStream(IpathUtility.propertiesFile);
	Properties pro = new Properties();
	pro.load(file);
	String value =pro.getProperty(key);
	return value;
}
}
