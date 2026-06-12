import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricketer implements Serializable{
	String Name;
	String Country;
	int runs;
	int wickets;
	int catches;
	
	public Cricketer(String name, String country, int runs, int wickets, int catches) {
		super();
		Name = name;
		Country = country;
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
public class FileProgram5 {

	public static void main(String[] args) throws IOException {
		Cricketer c1 = new Cricketer("virat","IND",19000,20,300);
		c1.display();
		FileOutputStream fos = new FileOutputStream("F:\\FileHandling\\Cricketer.txt");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(c1);
	}

}
