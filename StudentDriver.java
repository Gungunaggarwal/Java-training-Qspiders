package filehandlingexample;



	import java.io.FileOutputStream;
	import java.io.ObjectOutputStream;
	import java.io.*;
	public class StudentDriver {
	public static void main(String[] args) throws Exception{
		Student s=new Student(101,"dingaluu");
		FileOutputStream fs=new FileOutputStream("student.txt");
		ObjectOutputStream os=new ObjectOutputStream(fs);
		os.writeObject(s);
		os.close();
		//fs.getAbsolutePath();
		fs.close();
		
	}
	}


