import java.sql.Connection;
import java.sql.DriverManager;

public class DbTest {
    public static void main(String[] args) throws Exception {
        // 接続先のURL
        String url = "jdbc:mysql://localhost:3306/task_app"
                   + "?serverTimezone=Asia/Tokyo"
                   + "&useSSL=false";

        // ユーザー名とパスワード（自分の環境に合わせてね）
        String user = "root";
        String password = "S$!kei45#ksrl";

        // DBに接続
        Connection conn = DriverManager.getConnection(url, user, password);
        System.out.println("MySQLに接続できたよ！");

        var stmt = conn.prepareStatement("SELECT * FROM tasks");
        var rs = stmt.executeQuery();


        // 忘れずクローズ
        conn.close();
    }
}
