package Utilities;


	import org.testng.annotations.DataProvider;
	import java.io.IOException;

	public class DataProviderUtil {

	    @DataProvider(name = "LoginData")
	    public Object[][] getLoginData() throws IOException {
	        return ExcelUtility.readLoginData("testdata/LoginData.xlsx", "Sheet1");
	    }
	}


