
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileProgram2 {

	public static void main(String[] args) throws IOException {
		String P1 = "F:\\FileHandling\\Input2.txt";
		String P2 = "F:\\FileHandling\\Output2.txt";
		FileReader fr = new FileReader(P1);
		BufferedReader br = new BufferedReader(fr);
		int temp;
		FileWriter fw =  new FileWriter(P2);
		BufferedWriter bw  = new BufferedWriter(fw);
		
		while((temp=br.read())!=-1) {
			bw.write(temp);
		}
		bw.close();
		fr.close();
		fw.close();
		fr.close();

	}

}
