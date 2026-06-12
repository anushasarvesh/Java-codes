import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

class Cricketer1 implements Serializable{
	String Name;
	String Country;
	int runs;
	int wickets;
	int catches;
	
	public Cricketer1(String name, String country, int runs, int wickets, int catches) {
		super();
		this.Name = name;
		this.Country = country;
		this.runs = runs;  
		this.wickets = wickets;
		this.catches = catches;
	}
	
	void display() {
		System.out.println(Name);
		System.out.println(Country);
		System.out.println(runs);
		System.out.println(wickets);
		System.out.println(catches);
	}
}

public class FileProgram6 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		String p1 = "F:\\FileHandling\\Cricketer.txt";
		
		Cricketer1 c1 = new Cricketer1("virat","IND",19000,20,300);
	
		// Deserialization
		FileInputStream fis = new FileInputStream(p1);
		ObjectInputStream ois = new ObjectInputStream(fis);
		Cricketer1 c11 = (Cricketer1)ois.readObject();
		c11.display();
		
		ois.close();
		fis.close();
	}
}