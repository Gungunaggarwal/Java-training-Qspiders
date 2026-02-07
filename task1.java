package filehandlingexample;
import java.io.File;
import java.io.*;
public class task1 {
	public static void main(String[] args) throws IOException{
		
		File f = new File("D:File handling");
		f.mkdir();
		File f1=new File(f,"Sample.java");
		f1.createNewFile();
		File f2=new File(f,"Sample2.java");
		f2.createNewFile();
		File f3=new File(f,"Sample3.java");
		f3.createNewFile();
		File[] folder = f.listFiles();
		if(folder!=null) {
		for(File f4:folder) {
			System.out.println(f4.getName());
		}}
		FileWriter f6 = new FileWriter(f3);
		f6.write("hello");
		f6.close();
		
	//bufferwriter is more effucient,newLine() will be used for going to next line
				BufferedWriter b=new BufferedWriter(new FileWriter(f3));
				b.write("life");
				b.write("\n");
				b.write("haina");
				b.close();
				FileReader fr = new FileReader(f1);
				int read;
				while((read=fr.read())!=1) {
					System.out.println((char)read);
				}
				fr.close();
//		System.out.println(f.getAbsolutePath());
//		System.out.println(f1.getAbsolutePath());
//		System.out.println(f2.getAbsolutePath());
//		System.out.println(f3.getAbsolutePath());
		
	}

}
