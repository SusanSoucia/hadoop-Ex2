import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

/**
 * 文件删除器 - 基础功能版
 */
public class func9_FileDeleter {
    static FileSystem fs = ex2_1.fs;
    
    /**
     * 删除文件
     * @param hdfsPath 文件路径
     */
    static void delete(String hdfsPath) {
        if (!ex2_1.checkConnection()) return;
        
        try {
            Path path = new Path(hdfsPath);
            
            if (fs.exists(path)) {
                boolean success = fs.delete(path, false);  // false=不递归删除
                if (success) {
                    System.out.println("删除成功: " + hdfsPath);
                } else {
                    System.out.println("删除失败: " + hdfsPath);
                }
            } else {
                System.out.println("文件不存在: " + hdfsPath);
            }
            
        } catch (Exception e) {
            System.out.println("删除出错: " + e.getMessage());
        }
    }
}