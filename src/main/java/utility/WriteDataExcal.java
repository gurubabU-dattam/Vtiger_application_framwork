package utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * this is utility class  to write a data from Excel sheet
 * @author Gurubabu_dattam
 * @version 31-10-2025
 */
public class WriteDataExcal {
	/**
	 * this is the utility method to write data form excel sheet
	 * @param sheetname
	 * @param rowIndex
	 * @param cellindex
	 * @param cellvalue
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
public void WriteDataToExcel(String sheetname,int rowIndex,int cellindex,String cellvalue) throws EncryptedDocumentException, IOException {
	FileInputStream file = new FileInputStream("C:\\Users\\gurub\\OneDrive\\Desktop\\TestExample\\TestSheet.xls");
	Workbook wb=WorkbookFactory.create(file);
	Cell c =wb.getSheet(sheetname).getRow(rowIndex).getCell(cellindex);
	c.setCellValue(cellvalue);
	FileOutputStream fos = new FileOutputStream("C:\\Users\\gurub\\OneDrive\\Desktop\\TestExample\\TestSheet.xls");
	wb.write(fos);
	
}
}
