import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import java.util.Scanner;

/**
 * 目录删除器 - 基础功能版
 */
public class func10_DirectoryDeleter {
    static FileSystem fs = ex2_1.fs;
    
    /**
     * 删除目录
     * @param hdfsPath 目录路径
     */
    static void delete(String hdfsPath) {
        if (!ex2_1.checkConnection()) return;
        
        try {
            Path path = new Path(hdfsPath);
            
            if (!fs.exists(path)) {
                System.out.println("目录不存在: " + hdfsPath);
                return;
            }
            
            // 检查是否为目录
            if (!fs.getFileStatus(path).isDirectory()) {
                System.out.println("不是目录: " + hdfsPath);
                return;
            }
            
            // 检查目录是否为空
            boolean isEmpty = (fs.listStatus(path).length == 0);
            
            if (!isEmpty) {
                System.out.print("目录不为空，是否强制删除? (y/n): ");
                Scanner scanner = new Scanner(System.in);
                String choice = scanner.nextLine().trim().toLowerCase();
                
                if (!choice.equals("y")) {
                    System.out.println("取消删除");
                    return;
                }
            }
            
            // 执行删除（true=递归删除）
            boolean success = fs.delete(path, true);
            
            if (success) {
                System.out.println("删除成功: " + hdfsPath);
            } else {
                System.out.println("删除失败: " + hdfsPath);
            }
            
        } catch (Exception e) {
            System.out.println("删除出错: " + e.getMessage());
        }
    }
}