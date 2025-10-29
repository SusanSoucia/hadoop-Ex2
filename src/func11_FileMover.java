import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;

/**
 * 文件移动器 - 基础功能版
 */
public class func11_FileMover {
    static FileSystem fs = ex2_1.fs;
    
    /**
     * 移动文件
     * @param srcPath 源路径
     * @param dstPath 目标路径
     */
    static void move(String srcPath, String dstPath) {
        if (!ex2_1.checkConnection()) return;
        
        try {
            Path src = new Path(srcPath);
            Path dst = new Path(dstPath);
            
            if (!fs.exists(src)) {
                System.out.println("源文件不存在: " + srcPath);
                return;
            }
            
            boolean success = fs.rename(src, dst);
            
            if (success) {
                System.out.println("移动成功: " + srcPath + " -> " + dstPath);
            } else {
                System.out.println("移动失败: " + srcPath + " -> " + dstPath);
            }
            
        } catch (Exception e) {
            System.out.println("移动出错: " + e.getMessage());
        }
    }
}