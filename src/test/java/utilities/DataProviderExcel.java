package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderExcel {
	
	//String[][] datum;
	@DataProvider(name="dploginexcel")
	public String[][] loginData() throws IOException {
		String path=System.getProperty("user.dir")+"\\testData\\loginDeatil.xlsx";
		String sheetname="Sheet1";
		 //datum=null;
		int rows=ExcelUtility.getRowCount(path, sheetname);
		int cellInRow=ExcelUtility.getCellCount(path, sheetname, rows);
		String[][] datum=new String[rows][cellInRow-1];
		System.out.println(rows);
		System.out.println(cellInRow);
		for(int r=1;r<=rows;r++) {
			for(int c=0;c<cellInRow-1;c++) {
			String data=ExcelUtility.getCellData(path, sheetname, r, c);
			datum= new String[rows][cellInRow-1];//wrong line
			datum[r-1][c]=data;
			System.out.println(datum[r-1][c]);
			}
		}
		//ExcelUtility.getCellData(path, sheetname, 0, 0)
				
				         
		return datum;
		
	}
}
