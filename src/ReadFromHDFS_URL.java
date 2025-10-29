import java.io.*;
import java.net.URL;
import org.apache.hadoop.fs.FsUrlStreamHandlerFactory;

public class ReadFromHDFS_URL {
	static {
		URL.setURLStreamHandlerFactory(new FsUrlStreamHandlerFactory());
	}
	
	public static void main(String[] args) {
		if (args.length<1) {
			System.out.println("Usage: java ReadFromHDFS_URL <hdfs-file-path>");
			return;
		}
		String hdfsFilePath = args[0];
		
		try {
			URL url = new URL(hdfsFilePath);
			
			try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream(),"UTF-8"))){
				String line;
				while((line = br.readLine())!=null) {System.out.println(line);}
			}
				
			
		}catch(Exception e) {e.printStackTrace();}
	}

}
