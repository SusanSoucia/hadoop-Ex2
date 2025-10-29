import org.apache.hadoop.fs.FSDataInputStream;
import java.io.*;

public class MyFSDataInputStream extends FSDataInputStream{
	
	private FSDataInputStream in;
	private BufferedReader reader;
 
	public MyFSDataInputStream(FSDataInputStream in) {
		super(in);
		this.reader = new BufferedReader(new InputStreamReader(in));
	}
	
	// superclass.readLine() is a final method, which can not be override. 
	public String myReadLine() throws IOException{
		return reader.readLine();
	}
	
	@Override
	public void close() throws IOException{
		reader.close();
		if (in!=null)
			in.close();
	}
}