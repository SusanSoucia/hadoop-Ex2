import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.FileStatus;
import org.apache.hadoop.fs.Path;
import java.text.SimpleDateFormat;

/**
 * 目录扫描器 - 业务逻辑层
 * 功能：递归输出目录下所有文件信息
 */
public class func5_DirectoryScanner {
    static FileSystem fs = ex2_1.fs;
    
    /**
     * 递归显示目录下所有文件信息
     * @param hdfsPath HDFS目录路径
     */
    static void scanDirectory(String hdfsPath) {
        if (!ex2_1.checkConnection()) {
            return;
        }
        
        try {
            Path path = new Path(hdfsPath);
            if (!fs.exists(path)) {
                System.out.println("目录不存在: " + hdfsPath);
                return;
            }
            
            if (!fs.getFileStatus(path).isDirectory()) {
                System.out.println("路径不是目录: " + hdfsPath);
                return;
            }
            
            System.out.println("扫描目录: " + hdfsPath);
            System.out.println("==================================");
            scanRecursive(path, 0);
            
        } catch (Exception e) {
            System.out.println("扫描失败: " + e.getMessage());
        }
    }
    
    /**
     * 递归扫描目录
     */
    private static void scanRecursive(Path path, int depth) {
        try {
            FileStatus[] statusList = fs.listStatus(path);
            
            for (FileStatus status : statusList) {
                // 缩进显示层级 - 兼容低版本Java
                String indent = createIndent(depth);
                printFileInfo(status, indent);
                
                // 如果是目录，递归扫描
                if (status.isDirectory()) {
                    scanRecursive(status.getPath(), depth + 1);
                }
            }
            
        } catch (Exception e) {
            System.out.println(createIndent(depth) + "读取失败: " + path.toString());
        }
    }
    
    /**
     * 创建缩进字符串 - 兼容Java 8
     */
    private static String createIndent(int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("  ");  // 两个空格作为一个缩进级别
        }
        return indent.toString();
    }
    
    /**
     * 打印文件信息（简洁版）
     */
    private static void printFileInfo(FileStatus status, String indent) {
        String type = status.isDirectory() ? "D" : "F";
        String permission = status.getPermission().toString();
        String size = status.isDirectory() ? "-" : formatSize(status.getLen());
        String time = new SimpleDateFormat("MM-dd HH:mm")
                     .format(new java.util.Date(status.getModificationTime()));
        String name = status.getPath().getName();
        
        System.out.printf("%s%s %s %8s %s %s%n", 
                         indent, type, permission, size, time, name);
    }
    
    /**
     * 简化大小格式化
     */
    private static String formatSize(long size) {
        if (size < 1024) return size + "B";
        if (size < 1024 * 1024) return (size / 1024) + "K";
        if (size < 1024 * 1024 * 1024) return (size / (1024 * 1024)) + "M";
        return (size / (1024 * 1024 * 1024)) + "G";
    }
}