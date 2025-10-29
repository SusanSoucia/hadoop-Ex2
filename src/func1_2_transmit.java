import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Scanner;

import org.apache.hadoop.fs.*;

public class func1_2_transmit {
	static FileSystem fs = ex2_1.fs;
	
	//This method is for (1)
	static void uploadFile(String localPath,String hdfsPath) {
		if  (!ex2_1.checkConnection()) {
			return;
		}
		Path src = new Path(localPath);
		Path dst = new Path(hdfsPath);
		try {
			if (fs.exists(dst)) {
				
				System.out.println("file existed:"+hdfsPath);
				System.out.println("append to the end of this file?");
				Scanner scanner = new Scanner(System.in);
				String choice = scanner.nextLine().trim().toLowerCase();
				
				if (choice.equals("y")){
					try (InputStream in = new BufferedInputStream(new FileInputStream(localPath));
							OutputStream out = fs.append(dst)
							){
						byte[] buffer = new byte[1024];
						int len;
						while ((len = in.read(buffer))>0) {
							out.write(buffer,0,len);
						}
						System.out.println("successfully appended");
					}
					}else {
						fs.copyFromLocalFile(false,true,src,dst);
						System.out.println("successfully overwrote");
					}			
			}
			else {
				fs.copyFromLocalFile(false,true,src, dst);
				System.out.println("successfully uploaded");
			}
		}catch (IOException e) {e.printStackTrace();}
	}
	
	// The following 2 method is for (2)
	private static File autoRename(File file) {
		if(!file.exists()) return file;

		String name = file.getName();
		String parent = file.getParent();
		String baseName;
		String extension = "";
		
		
		int dotIndex = name.lastIndexOf(".");
		if (dotIndex !=-1) {
			baseName = name.substring(0,dotIndex);
			extension = name.substring(dotIndex);
		}else {
			baseName = name;
		}
		int counter =1;
		File newFile;
		do {
			newFile = new File(parent, baseName+"("+counter+")"+extension);
			counter++;
		}while (newFile.exists());
	return newFile;	
	}

	static void downloadFile(String hdfsPath,String localDir) {
		try {
			Path src = new Path(hdfsPath);
			File localFile = new File(localDir);
			
			if(localFile.isDirectory()) {
				String fileName = src.getName();
				localFile = new File(localFile,fileName);
			}
			
			File renamedFile = autoRename(localFile);
			
			fs.copyToLocalFile(false,src,new Path(renamedFile.getAbsolutePath()));
			System.out.println("successfully downloaded to :"+renamedFile.getAbsolutePath());
			
		}catch(Exception e) {e.printStackTrace();}
	}
}