import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricketer2 implements Serializable{
	String Name;
	String Country;
	transient int runs;
	int wickets;
	transient int catches;
	
	public Cricketer2(String name, String country, int runs, int wickets, int catches) {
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
public class FileProgram7 {

	public static void main(String[] args) throws IOException {
		Cricketer2 c1 = new Cricketer2("virat","IND",19000,20,300);
		c1.display();
		FileOutputStream fos = new FileOutputStream("F:\\FileHandling\\Cricketer.txt");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(c1);
	}

}
