import org.apache.hadoop.fs.FileStatus;
import org.apache.hadoop.fs.Path;
import java.text.SimpleDateFormat;
import org.apache.hadoop.fs.FileSystem;
/**
 * 文件信息查看器 - 业务逻辑层（简化版）
 * 功能：显示HDFS文件的基本信息
 */
public class func4_FileInfoViewer {
    static FileSystem fs = ex2_1.fs;
    
    /**
     * 显示文件基本信息
     * @param hdfsPath HDFS文件路径
     */
    static void showFileInfo(String hdfsPath) {
        // 检查HDFS连接状态
        if (!ex2_1.checkConnection()) {
            return;
        }
        
        try {
            Path path = new Path(hdfsPath);
            
            // 检查路径是否存在
            if (!fs.exists(path)) {
                System.out.println("文件不存在: " + hdfsPath);
                return;
            }
            
            // 获取文件状态
            FileStatus status = fs.getFileStatus(path);
            
            // 显示基本信息
            printBasicInfo(status);
            
        } catch (Exception e) {
            System.out.println("获取文件信息失败: " + e.getMessage());
        }
    }
    
    /**
     * 打印基本文件信息
     */
    private static void printBasicInfo(FileStatus status) {
        // 文件类型
        String type = status.isDirectory() ? "目录" : "文件";
        
        // 权限信息
        String permission = status.getPermission().toString();
        
        // 文件大小
        long size = status.getLen();
        String sizeStr = formatSize(size);
        
        // 修改时间
        String modifyTime = new SimpleDateFormat("yyyy-MM-dd HH:mm")
                .format(new java.util.Date(status.getModificationTime()));
        
        // 路径
        String path = status.getPath().toString();
        
        // 输出基本信息
        System.out.println("路径: " + path);
        System.out.println("类型: " + type);
        System.out.println("权限: " + permission);
        System.out.println("大小: " + sizeStr);
        System.out.println("修改时间: " + modifyTime);
        System.out.println("所有者: " + status.getOwner());
    }
    
    /**
     * 简化的大小格式化
     */
    private static String formatSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return (size / 1024) + " KB";
        } else if (size < 1024 * 1024 * 1024) {
            return (size / (1024 * 1024)) + " MB";
        } else {
            return (size / (1024 * 1024 * 1024)) + " GB";
        }
    }
}