import java.io.*;
import org.apache.hadoop.fs.*;

public class func3_outputToTerminal {
	public static void printFile(String hdfsPath) {
		try {
			FileSystem fs = ex2_1.fs;
			Path path = new Path(hdfsPath);
			
			FSDataInputStream inputStream = fs.open(path);
			BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
			System.out.println("File content("+hdfsPath+"):");
			String line;
			while((line=reader.readLine())!=null) {
				System.out.println(line);
			}
			reader.close();
		}catch (IOException e) {e.printStackTrace();}
	}
}