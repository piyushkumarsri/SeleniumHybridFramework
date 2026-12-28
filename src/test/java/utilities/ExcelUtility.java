package utilities;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

public static FileInputStream fis;
public static FileOutputStream fos;
public static XSSFWorkbook wb;
public static XSSFSheet sh;
public static XSSFRow row;
public static XSSFCell cell;

public static int getRowCount(String path, String sheetName) throws IOException {
	fis=new FileInputStream(path);
	wb=new XSSFWorkbook(fis);
	sh=wb.getSheet(sheetName);
	int numOfRows=sh.getLastRowNum();
	wb.close();
	fis.close();
	return numOfRows;

}
public static int getCellCount(String path, String sheetName, int ronum) throws IOException {
	fis=new FileInputStream(path);
	wb=new XSSFWorkbook(fis);
	sh=wb.getSheet(sheetName);
	row=sh.getRow(ronum);
	int lastCell=row.getLastCellNum();
	wb.close();
	fis.close();
	return lastCell;
	
	
	
}
public static String getCellData(String path, String sheetName, int ronum, int c) throws IOException {
	fis=new FileInputStream(path);
	wb=new XSSFWorkbook(fis);
	sh=wb.getSheet(sheetName);
	row=sh.getRow(ronum);
	cell=row.getCell(c);
	String data;
	try {
		//data=cell.toString();
		DataFormatter formatter = new DataFormatter(); // POI  formatter object
		data = formatter.formatCellValue(cell); // remove decimal
		return data;
		
	}catch(Exception ex) {
		data="";
	}
	wb.close();
	fis.close();
	return data;
	
}
public static void setCellData(String path, String sheetName, int ronum, int c, String data) throws IOException {
	fis=new FileInputStream(path);
	wb=new XSSFWorkbook(fis);
	sh=wb.getSheet(sheetName);
	if(sh==null) {
		sh=wb.createSheet(sheetName);
	}
	row=sh.getRow(ronum);
	if(row==null) {
		row=sh.createRow(ronum);
	}
	cell=row.getCell(c);
	if(cell==null) {
		cell=row.createCell(c);
	}
	cell.setCellValue(data);
	fos=new FileOutputStream(path);
	wb.write(fos);

	wb.close();
	fis.close();
	fos.close();
	
	
}
}
