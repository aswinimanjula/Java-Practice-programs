package hemu;
import java.io.*;
public class hemu{
	public static void main(String[] args) {
		try {
			FileReader file=new FileReader("student.txt");
			System.out.println("file open by aishuu");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
	}
}