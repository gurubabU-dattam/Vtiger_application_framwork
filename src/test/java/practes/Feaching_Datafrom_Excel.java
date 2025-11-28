package practes;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Feaching_Datafrom_Excel {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	FileInputStream file = new FileInputStream("C:\\Users\\gurub\\OneDrive\\Desktop\\TestExample\\TestSheet.xls");
	Workbook wb =WorkbookFactory.create(file);
	Sheet sh=wb.getSheet("Animals");
	Row r=sh.getRow(0);
	Cell c =r.getCell(0);
	String value=c.getStringCellValue();
	System.out.println(value);
}
}
