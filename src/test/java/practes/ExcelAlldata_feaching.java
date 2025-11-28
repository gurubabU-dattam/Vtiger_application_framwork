package practes;

import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.EncryptedDocumentException;

import utility.ExcelUtelity;

public class ExcelAlldata_feaching {
public static void main(String[] args) throws EncryptedDocumentException, IOException {
	ExcelUtelity  uti=new ExcelUtelity ();
	ArrayList<String>all=uti.getAlldataFromexcl("LEADS", 1, 1);
	for(String s:all) {
		System.out.println(s);
	}
	
}

}
