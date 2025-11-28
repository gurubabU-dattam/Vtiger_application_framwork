package practes;

import java.io.IOException;

import utility.PropertiesUtility;

public class TestPro {
public static void main(String[] args) throws IOException {
	PropertiesUtility pro=	new PropertiesUtility();
	String valu=pro.getFromproperties("url");
	String name=pro.getFromproperties("username");
	String pas=pro.getFromproperties("pasword");
	System.out.println(valu);
	System.out.println(name);
	System.out.println(pas);
	
}
}
