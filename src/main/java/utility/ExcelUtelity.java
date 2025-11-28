package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * This is a utility package for Excel  data fetching 
 * @author Gurubabu_dattam
 * @version 30-10-2025
 */

public class ExcelUtelity {
	/**
	 * this is generic method to fetch single data from excel file
	 * @param sheetname
	 * @param row
	 * @param cell
	 * @return String 
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
public String getSingleDataFromexcel(String sheetname,int row,int cell) throws EncryptedDocumentException, IOException {
	FileInputStream file = new FileInputStream(IpathUtility.excelpath);
	Workbook wb=WorkbookFactory.create(file);
	Cell c=wb.getSheet(sheetname).getRow(row).getCell(cell);
	DataFormatter format=new DataFormatter();
	String value =format.formatCellValue(c);
	return value;
	
}

/**
 * This is generic method fetch all data from Excel sheet
 * @param sheetname
 * @param rowindex
 * @param cellindex
 * @return ArrayList
 * @throws EncryptedDocumentException
 * @throws IOException
 */

public ArrayList<String>getAlldataFromexcl(String sheetname,int rowindex,int cellindex) throws EncryptedDocumentException, IOException {
	FileInputStream file = new FileInputStream(IpathUtility.excelpath);
	Workbook wb=WorkbookFactory.create(file);
	Sheet sh=wb.getSheet(sheetname);
	int lastrow =sh.getLastRowNum();
	DataFormatter df = new DataFormatter();
	ArrayList<String> a1=new ArrayList<String>();
	for(int i=rowindex;i<=lastrow;i++) {
		Row r =sh.getRow(i);
		int lastcellindex=r.getLastCellNum();
		for(int j=cellindex;j<=lastcellindex;j++) {
			Cell c =r.getCell(j);
			String value=df.formatCellValue(c);
			a1.add(value);
		}
	}
	return a1;
}
}
