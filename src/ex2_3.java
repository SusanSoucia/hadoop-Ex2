import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

import org.apache.hadoop.fs.FsUrlStreamHandlerFactory;

public class ex2_3 {
    static {
        // 只允许注册一次，否则会抛异常
        URL.setURLStreamHandlerFactory(new FsUrlStreamHandlerFactory());
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.out.println("用法：java ReadHDFSFile <hdfs文件路径>");
            System.exit(1);
        }

        String filePath = args[0];
        URL url = new URL(filePath);
        BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()));

        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }
}
