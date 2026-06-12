import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileProgram3 {

	public static void main(String[] args) throws IOException {
		String P1 = "F:\\FileHandling\\Input2.txt";
		String P2 = "F:\\FileHandling\\Output2.txt";
		FileInputStream fis = new FileInputStream(P1);
		BufferedInputStream bis = new BufferedInputStream(fis);
		int temp;
		FileOutputStream fos = new FileOutputStream(P1);
		BufferedOutputStream bos = new BufferedOutputStream(fos);
		while((temp=bis.read())!=-1) {
			bos.write(temp);
		}
		bos.close();
		bis.close();
		fos.close();
		fis.close();

	}

}