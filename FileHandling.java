import java.io.*;
import java.io.FileNotFoundException;

public class FileHandling {

	public static void main(String[] args) throws IOException {
		String p1 = "F:\\input.txt";
		String p2 = "F:\\output.txt";
		FileInputStream fis = new FileInputStream(p1);
		int temp;
		FileOutputStream fos = new FileOutputStream(p2);
		while((temp = fis.read())!=-1)
		{
			fos.write(temp);
		}
		fos.close();
		fis.close();
		}
		
	

	}


