package utilities;

import org.testng.annotations.DataProvider;

public class DataProviderTestData {
	@DataProvider(name="dplogin")
	public String[][] loginData() {
		String[][] datum= {
				{"savkej117@mail.com","ert456@@"},
				{"kej117@mail.com","123abcd"},
				{"saurabh@gmail.com","123456"}
				
				
				         };
		return datum;
		
	}
}
