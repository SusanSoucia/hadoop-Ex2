import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.FSDataOutputStream;

/**
 * 文件操作器 - 业务逻辑层
 * 功能：文件的创建和删除操作
 */
public class func6_FileOperator {
    static FileSystem fs = ex2_1.fs;
    
    /**
     * 创建文件（自动创建目录）
     * @param hdfsPath HDFS文件路径
     * @return 是否创建成功
     */
    static boolean createFile(String hdfsPath) {
        if (!ex2_1.checkConnection()) {
            return false;
        }
        
        try {
            Path path = new Path(hdfsPath);
            Path parentDir = path.getParent();
            
            // 自动创建父目录（如果不存在）
            if (parentDir != null && !fs.exists(parentDir)) {
                fs.mkdirs(parentDir);
                System.out.println("创建目录: " + parentDir);
            }
            
            // 创建空文件
            FSDataOutputStream out = fs.create(path);
            out.close();
            
            System.out.println("创建文件成功: " + hdfsPath);
            return true;
            
        } catch (Exception e) {
            System.out.println("创建文件失败: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * 创建文件并写入内容
     * @param hdfsPath HDFS文件路径
     * @param content 文件内容
     * @return 是否创建成功
     */
    static boolean createFileWithContent(String hdfsPath, String content) {
        if (!ex2_1.checkConnection()) {
            return false;
        }
        
        try {
            Path path = new Path(hdfsPath);
            Path parentDir = path.getParent();
            
            // 自动创建父目录（如果不存在）
            if (parentDir != null && !fs.exists(parentDir)) {
                fs.mkdirs(parentDir);
                System.out.println("创建目录: " + parentDir);
            }
            
            // 创建文件并写入内容
            FSDataOutputStream out = fs.create(path);
            out.write(content.getBytes());
            out.close();
            
            System.out.println("创建文件成功: " + hdfsPath);
            return true;
            
        } catch (Exception e) {
            System.out.println("创建文件失败: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * 删除文件
     * @param hdfsPath HDFS文件路径
     * @return 是否删除成功
     */
    static boolean deleteFile(String hdfsPath) {
        if (!ex2_1.checkConnection()) {
            return false;
        }
        
        try {
            Path path = new Path(hdfsPath);
            
            if (!fs.exists(path)) {
                System.out.println("文件不存在: " + hdfsPath);
                return false;
            }
            
            boolean result = fs.delete(path, false);  // false表示不递归删除
            
            if (result) {
                System.out.println("删除文件成功: " + hdfsPath);
            } else {
                System.out.println("删除文件失败: " + hdfsPath);
            }
            
            return result;
            
        } catch (Exception e) {
            System.out.println("删除文件失败: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * 递归删除文件或目录
     * @param hdfsPath HDFS路径
     * @return 是否删除成功
     */
    static boolean deleteRecursive(String hdfsPath) {
        if (!ex2_1.checkConnection()) {
            return false;
        }
        
        try {
            Path path = new Path(hdfsPath);
            
            if (!fs.exists(path)) {
                System.out.println("路径不存在: " + hdfsPath);
                return false;
            }
            
            boolean result = fs.delete(path, true);  // true表示递归删除
            
            if (result) {
                System.out.println("递归删除成功: " + hdfsPath);
            } else {
                System.out.println("递归删除失败: " + hdfsPath);
            }
            
            return result;
            
        } catch (Exception e) {
            System.out.println("删除失败: " + e.getMessage());
            return false;
        }
    }
}