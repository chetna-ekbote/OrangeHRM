package orangeHRM_scenario1;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileReading {
	public static Object[][] senddata(String filePath,String Sheetname ) throws IOException {
		try (
	FileInputStream fis = new FileInputStream(new File(filePath));
	XSSFWorkbook wb = new XSSFWorkbook(fis)){
	XSSFSheet sheet = wb.getSheet(Sheetname);
	

	int totalRows = sheet.getPhysicalNumberOfRows();
	int totalColumns = sheet.getRow(0).getPhysicalNumberOfCells();
	Object [][] data = new Object[totalRows-1][totalColumns];

	for(int i=1; i< totalRows;i++) {
	XSSFRow	rows = sheet.getRow(i); 
	for(int j=0 ; j< totalColumns; j++) {
		data[i - 1][j] = rows.getCell(j).toString();
		  }
	}
		return data;
		
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return null;
	}
}
