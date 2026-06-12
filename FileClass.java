import java.io.File;
import java.io.IOException;

public class FileClass {
	public static void main(String[] args) throws IOException {
		String p1 = "F:\\FileHandling\\File1.txt";
		File f1 = new File(p1);
		f1.createNewFile();
		System.out.println(f1.exists());// checks if the file in the path exists or not
		System.out.println(f1.canExecute());//checks if the file is have execute rights
		System.out.println(f1.canWrite());//checks if the file has write access or not
		System.out.println(f1.canRead());//checks if the file has read access or not
		System.out.println(f1.getAbsoluteFile());//Display the file path
		System.out.println(f1.getAbsolutePath());//Display the file path
		System.out.println(f1.getCanonicalPath());//Display the file path
		System.out.println(f1.getFreeSpace());//Display the space unallocated in bytes
		System.out.println(f1.getName());//Display the file name
		System.out.println(f1.getParent());// Display the root path
		System.out.println(f1.getPath());//Display the file path
		System.out.println(f1.getTotalSpace());//Display the available space in bytes
		System.out.println(f1.getUsableSpace());//Display the usable space
		System.out.println(f1.hashCode());//unique vale for file object
		System.out.println(f1.isAbsolute());//checks if it is an absolute path
		System.out.println(f1.isDirectory());//checks if the path points to directory
		System.out.println(f1.isFile());//checks if the path points to file
		System.out.println(f1.isHidden());//checks if the path points to hidden file
		File f2 = new File("F:\\FileHandling\\File2.txt");
		System.out.println(f2.isHidden());
		System.out.println(f1.lastModified());//last modified value in terms of long
		System.out.println(f1.length());//prints total number of characters in the file 
	
		
	}

}
