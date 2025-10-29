import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.fs.FSDataOutputStream;
import org.apache.hadoop.fs.FSDataInputStream;

/**
 * 文件内容追加器 - 基础功能版
 */
public class func8_FileAppender {
    static FileSystem fs = ex2_1.fs;
    
    /**
     * 向文件追加内容
     * @param hdfsPath 文件路径
     * @param content 要追加的内容
     * @param toEnd true=追加到结尾, false=插入到开头
     */
    static void append(String hdfsPath, String content, boolean toEnd) {
        if (!ex2_1.checkConnection()) return;
        
        try {
            Path path = new Path(hdfsPath);
            
            if (!fs.exists(path)) {
                // 文件不存在，直接创建
                FSDataOutputStream out = fs.create(path);
                out.write(content.getBytes());
                out.close();
                System.out.println("创建文件并写入: " + hdfsPath);
                return;
            }
            
            if (toEnd) {
                // 追加到结尾
                FSDataOutputStream out = fs.append(path);
                out.write(content.getBytes());
                out.close();
                System.out.println("已追加到结尾: " + hdfsPath);
            } else {
                // 插入到开头：读取原内容 + 写入新内容 + 写入原内容
                FSDataInputStream in = fs.open(path);
                byte[] buffer = new byte[1024];
                StringBuilder oldContent = new StringBuilder();
                int bytesRead;
                
                while ((bytesRead = in.read(buffer)) > 0) {
                    oldContent.append(new String(buffer, 0, bytesRead));
                }
                in.close();
                
                FSDataOutputStream out = fs.create(path);
                out.write(content.getBytes());
                out.write(oldContent.toString().getBytes());
                out.close();
                System.out.println("已插入到开头: " + hdfsPath);
            }
            
        } catch (Exception e) {
            System.out.println("操作失败: " + e.getMessage());
        }
    }
}