import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileClass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			String p1="F:\\FileHandling\\File1.txt";
			FileWriter fw = new FileWriter(p1);
			fw.write("Hello Welcome to GQT");
			fw.close();
			System.out.println("Reading the Data from the file:");
			FileReader fr = new FileReader(p1);
			Scanner sc = new Scanner(fr);
			while(sc.hasNextLine()) {
				String temp = sc.next();
				System.out.println(temp);
				}
			sc.close();
			fr.close();		
		}
		catch (IOException e) {
			e.printStackTrace();

	}

	}
}
