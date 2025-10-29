import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import java.io.IOException;

public class ex2_1 {
    public static FileSystem fs = null;
    
    static String user = System.getProperty("user.name");
    static String hdfsPath = "/user/" + user;
    static String localPath = "/home/" + user;
    
    static void connect() {
        try {
            Configuration conf = new Configuration();

            // 明确加载 Hadoop 配置文件（可选，但更安全）
            conf.addResource(new Path(localPath+"/hadoop/etc/hadoop/core-site.xml"));
            conf.addResource(new Path(localPath+"/hadoop/etc/hadoop/hdfs-site.xml"));

            // 必须参数
            conf.set("fs.defaultFS", "hdfs://localhost:9000");
            conf.set("fs.hdfs.impl", "org.apache.hadoop.hdfs.DistributedFileSystem");

            // 单节点测试
            conf.set("dfs.replication", "1");
            conf.set("dfs.client.block.write.replace-datanode-on-failure.enable", "false");

            // 确保 append 可用
            conf.set("dfs.support.append", "true");

            fs = FileSystem.get(conf);
            System.out.println("Connected to HDFS: " + fs.getUri());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    static boolean checkConnection() {
        if (fs == null){
            System.out.println("no connection to hdfs now;Please call connect()");
            return false;
        }
        return true;
    }
    
    static void close() throws IOException{
        if(fs != null) {
            fs.close();
            System.out.println("HDFS connection closed.");
        }
    }
}