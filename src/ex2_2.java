import java.io.*;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.FileSystem;


public class ex2_2 {
	public static void main(String args[]) {
		try {
		ex2_1.connect();
		Path filePath = new Path(ex2_1.hdfsPath+"/merge.txt");
		FileSystem fs = ex2_1.fs;
		MyFSDataInputStream myStream = new MyFSDataInputStream(fs.open(filePath));
		String line;
		line = myStream.myReadLine();
		System.out.println(line);
		myStream.close();
		ex2_1.close();
	}catch (Exception e){e.printStackTrace();}
		}
}
