package practes;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;

import utility.ExcelUtelity;



public class FeachingAlldata {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	ExcelUtelity  fech=new ExcelUtelity ();
	System.out.println(fech.getSingleDataFromexcel("LEADS", 1, 3));
}
}
