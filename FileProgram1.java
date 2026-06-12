import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileProgram1 {

	public static void main(String[] args) throws IOException {
		String P1 = "F:\\FileHandling\\Input1.txt";
		String P2 = "F:\\FileHandling\\Output1.txt";
		FileReader fr = new FileReader(P1);
		int temp;
		FileWriter fw =  new FileWriter(P2);
		while((temp=fr.read())!=-1) {
			fw.write(temp);
		}
		fw.close();
		fr.close();

	}

}
