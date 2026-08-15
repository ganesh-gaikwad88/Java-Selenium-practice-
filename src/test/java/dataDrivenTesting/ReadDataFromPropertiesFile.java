package dataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;

public class ReadDataFromPropertiesFile {
	public static void main(String[] args) throws IOException {
		
		//create object of file class 
		File file = new File("C:\\Users\\DELL\\OneDrive\\Desktop\\ReadData.properties");
		//create object of FileInputstream
		FileInputStream fis = new FileInputStream(file);
		//cerate the object of properties class
	     Properties prop = new Properties();
	     //loading the data in the properties file in key value format 
	     prop.load(fis);
	     //reading the data from properties file using the key name 
	     String fn = prop.getProperty("FirstName");
	     String ln = prop.getProperty("LastName");
	     String eid = prop.getProperty("Email");
	     String cont = prop.getProperty("Contact");
	     
	     //verify is the data is read properly and print 
	     System.out.println("The First Name of the User is :"+fn);
	     System.out.println("The Last Name of the user is :"+ln);
	     System.out.println("The Email Id of the user is :"+eid);
	     System.out.println("The Contact of the user is :"+cont);
	     

	}

}
