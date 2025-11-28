package practes;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import utility.ExcelUtelity;



public class ExcetDataFeaching_UsingGenericmethod {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	ExcelUtelity  uti = new ExcelUtelity();
	String value =uti.getSingleDataFromexcel("LEADS", 1, 1);
	System.out.println(value);
	
}
}
