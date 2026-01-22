package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	private static Properties prop = new Properties();
	public static void main(String args[] ) throws IOException {
//		loadProperties();
		System.out.println(get("baseUrl"));
}
//	public static void loadProperties() throws IOException {
		static {
		try {
			FileInputStream fis = new FileInputStream("src/test/resources/Config.properties");
			prop.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static String get(String key) {
		return prop.getProperty(key);
		
	}
	
	
}