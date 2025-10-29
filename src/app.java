import java.io.*;
import java.util.Scanner;
import org.apache.hadoop.fs.*;

public class app {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println(ex2_1.user);
			ex2_1.connect();
			FileSystem fs = ex2_1.fs;
			System.out.println("✅ 已连接到 HDFS！");
			
			pause(sc);
			
			// （1）文件上传，将本地文件上传到HDFS
			System.out.println("📂 上传文件到 HDFS...");
			func1_2_transmit.uploadFile(ex2_1.localPath+"/Ex2_test.txt","上传.txt");
			System.out.println("✅ 上传完成！");
			pause(sc);
			
			
			// （2）文件下载，从HDFS将文件下载到本地
			System.out.println("📥 从 HDFS 下载文件到本地...");
			func1_2_transmit.downloadFile(ex2_1.hdfsPath+"/merge.txt" ,ex2_1.localPath+"/");
			System.out.println("✅ 下载完成！");
			pause(sc);
			
			// （3）将 HDFS 中指定文件的内容输出到终端中
			System.out.println("🖨 输出 HDFS 文件内容:");
			func3_outputToTerminal.printFile("file2.txt");
			pause(sc);
		
			// （4）显示 HDFS 中指定的文件的读写权限、大小、创建时间、路径等信息
			System.out.println("ℹ️ 文件信息:");
			func4_FileInfoViewer.showFileInfo("file2.txt");
			pause(sc);
			
			// （5）给定 HDFS 中某一个目录，输出该目录下的所有文件的读写权限、大小、
			//创建 时间、路径等信息，如果该文件是目录，则递归输出该目录下所有文件相关信息
			System.out.println("📁 扫描目录:");
			func5_DirectoryScanner.scanDirectory(ex2_1.hdfsPath);
			pause(sc);
			
			// （6）提供一个 HDFS 内的文件的路径，对该文件进行创建和删除操作。如果文件所 在目录不存在，则自动创建目录
			//func6_FileOperator.createFile("/user/hadoop/newdir/empty_file.txt");
			System.out.println("🧾 创建带内容文件...");
            func6_FileOperator.createFileWithContent(ex2_1.hdfsPath+"/newdir/content_file.txt", "Hello HDFS!\nThis is a test file.");
            func5_DirectoryScanner.scanDirectory(ex2_1.hdfsPath+"/newdir");
            pause(sc);
            
            System.out.println("🗑 删除文件...");
            func6_FileOperator.deleteFile(ex2_1.hdfsPath+"/newdir/content_file.txt");
            func5_DirectoryScanner.scanDirectory(ex2_1.hdfsPath+"/newdir");
			pause(sc);
			
			// （7）提供一个 HDFS 的目录的路径，对该目录进行创建和删除操作
			//创建目录时， 如果目录文件所在目录不存在则自动创建相应目录；删除目录时，由用户指定 当该目录不为空时是否还删除该目录
			System.out.println("📂 创建多级目录...");
            func7_DirectoryOperator.createDirectory(ex2_1.hdfsPath+"/project/data/input");
            func7_DirectoryOperator.createDirectory(ex2_1.hdfsPath+"/project/data/output");
            func5_DirectoryScanner.scanDirectory(ex2_1.hdfsPath+"/project");
            pause(sc);
            // 在新建目录中创建一些文件
            //func6_FileOperator.createFileWithContent("/user/hadoop/project/data/input/file1.txt", "test data 1");
            //func6_FileOperator.createFileWithContent("/user/hadoop/project/data/input/file2.txt", "test data 2");
            // 显示目录结构
            //func5_DirectoryScanner.scanDirectory("/user/hadoop/project");
            // 检查目录状态
            //System.out.println("data目录: " + func7_DirectoryOperator.checkDirectoryStatus("/user/hadoop/project/data"));
            //System.out.println("input目录: " + func7_DirectoryOperator.checkDirectoryStatus("/user/hadoop/project/data/input"));
            // 删除非空目录（会询问用户）
            System.out.println("🗑 删除目录...");
            func7_DirectoryOperator.deleteDirectory(ex2_1.hdfsPath+"/project/data");
            // 显示删除后的结果
            func5_DirectoryScanner.scanDirectory(ex2_1.hdfsPath+"/project");
            pause(sc);
			
            // （8）向 HDFS 中指定的文件追加内容，由用户指定内容追加到原有文件的开头或结尾
			// 文件追加操作
            System.out.println("🧩 向文件追加内容...");
            func8_FileAppender.append("test.txt", "开头内容\n", false);  // 插入开头
            func8_FileAppender.append("test.txt", "结尾内容\n", true);   // 追加结尾
            // 显示结果
            func3_outputToTerminal.printFile("test.txt");
            pause(sc);
            
            // （9）删除 HDFS 中指定的文件
			// 创建测试文件
            //func8_FileAppender.append("test.txt", "测试内容\n", true);
            // 显示文件信息
            //func4_FileInfoViewer.showFileInfo("test.txt");
            // 删除文件
            System.out.println("🗑 删除文件 test.txt...");
            //func9_FileDeleter.delete("test.txt");
            // 验证删除
            func9_FileDeleter.delete("test.txt");  // 再次删除会提示不存在
            pause(sc);
            
            // （10）删除 HDFS 中指定的目录，由用户指定目录中如果存在文件时是否删除目录
            // 创建测试目录和文件
            System.out.println("🗑 删除非空目录 "+ex2_1.hdfsPath+"/test_dir...");
            //func7_DirectoryOperator.createDirectory("/user/hadoop/test_dir");
            //func8_FileAppender.append("/user/hadoop/test_dir/file1.txt", "文件1内容\n", true);
            //func8_FileAppender.append("/user/hadoop/test_dir/file2.txt", "文件2内容\n", true);
            // 显示目录结构
            //func5_DirectoryScanner.scanDirectory("/user/hadoop/test_dir");
            // 删除非空目录（会询问用户）
            func10_DirectoryDeleter.delete(ex2_1.hdfsPath+"/test_dir");
            pause(sc);
            
            // （11）在 HDFS 中，将文件从源路径移动到目的路径
            // 创建测试文件
            System.out.println("🚚 移动文件...");
            func8_FileAppender.append("source_file.txt", "测试文件内容\n", true);
            // 显示源文件信息
            func4_FileInfoViewer.showFileInfo("source_file.txt");
            // 移动文件
            func11_FileMover.move("source_file.txt", "moved_file.txt");
            // 验证移动结果
            func4_FileInfoViewer.showFileInfo("moved_file.txt");
            func9_FileDeleter.delete("source_file.txt");  // 源文件应该不存在了
            pause(sc);
			
			
			ex2_1.close();
			System.out.println("✅ 所有测试完成，已断开 HDFS 连接。");
		}catch(Exception e) {e.printStackTrace();}
	}

	private static void pause(Scanner sc) {
		System.out.print("按回车继续...");
		sc.nextLine();
	}
}