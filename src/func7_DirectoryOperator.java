import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import java.util.Scanner;

/**
 * 目录操作器 - 业务逻辑层
 * 功能：目录的创建和删除操作
 */
public class func7_DirectoryOperator {
    static FileSystem fs = ex2_1.fs;
    
    /**
     * 创建目录（自动创建父目录）
     * @param hdfsPath HDFS目录路径
     * @return 是否创建成功
     */
    static boolean createDirectory(String hdfsPath) {
        if (!ex2_1.checkConnection()) {
            return false;
        }
        
        try {
            Path path = new Path(hdfsPath);
            
            if (fs.exists(path)) {
                System.out.println("目录已存在: " + hdfsPath);
                return true;
            }
            
            // 自动创建所有不存在的父目录
            boolean result = fs.mkdirs(path);
            
            if (result) {
                System.out.println("创建目录成功: " + hdfsPath);
            } else {
                System.out.println("创建目录失败: " + hdfsPath);
            }
            
            return result;
            
        } catch (Exception e) {
            System.out.println("创建目录失败: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * 删除目录
     * @param hdfsPath HDFS目录路径
     * @return 是否删除成功
     */
    static boolean deleteDirectory(String hdfsPath) {
        if (!ex2_1.checkConnection()) {
            return false;
        }
        
        try {
            Path path = new Path(hdfsPath);
            
            if (!fs.exists(path)) {
                System.out.println("目录不存在: " + hdfsPath);
                return false;
            }
            
            // 检查是否为目录
            if (!fs.getFileStatus(path).isDirectory()) {
                System.out.println("路径不是目录: " + hdfsPath);
                return false;
            }
            
            // 检查目录是否为空
            boolean isEmpty = (fs.listStatus(path).length == 0);
            
            if (!isEmpty) {
                System.out.println("目录不为空: " + hdfsPath);
                System.out.print("是否强制删除? (y/n): ");
                
                Scanner scanner = new Scanner(System.in);
                String choice = scanner.nextLine().trim().toLowerCase();
                
                if (!choice.equals("y")) {
                    System.out.println("取消删除操作");
                    return false;
                }
            }
            
            // 执行删除（递归删除所有内容）
            boolean result = fs.delete(path, true);
            
            if (result) {
                System.out.println("删除目录成功: " + hdfsPath);
            } else {
                System.out.println("删除目录失败: " + hdfsPath);
            }
            
            return result;
            
        } catch (Exception e) {
            System.out.println("删除目录失败: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * 强制删除目录（不询问）
     * @param hdfsPath HDFS目录路径
     * @return 是否删除成功
     */
    static boolean forceDeleteDirectory(String hdfsPath) {
        if (!ex2_1.checkConnection()) {
            return false;
        }
        
        try {
            Path path = new Path(hdfsPath);
            
            if (!fs.exists(path)) {
                System.out.println("目录不存在: " + hdfsPath);
                return false;
            }
            
            boolean result = fs.delete(path, true);
            
            if (result) {
                System.out.println("强制删除目录成功: " + hdfsPath);
            } else {
                System.out.println("强制删除目录失败: " + hdfsPath);
            }
            
            return result;
            
        } catch (Exception e) {
            System.out.println("强制删除目录失败: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * 检查目录是否存在且为空
     * @param hdfsPath HDFS目录路径
     * @return 目录状态信息
     */
    static String checkDirectoryStatus(String hdfsPath) {
        if (!ex2_1.checkConnection()) {
            return "无连接";
        }
        
        try {
            Path path = new Path(hdfsPath);
            
            if (!fs.exists(path)) {
                return "不存在";
            }
            
            if (!fs.getFileStatus(path).isDirectory()) {
                return "不是目录";
            }
            
            boolean isEmpty = (fs.listStatus(path).length == 0);
            return isEmpty ? "空目录" : "非空目录";
            
        } catch (Exception e) {
            return "检查失败: " + e.getMessage();
        }
    }
}