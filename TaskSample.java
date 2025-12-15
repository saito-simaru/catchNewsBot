import java.util.ArrayList;
import java.util.Scanner;

public class TaskSample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("番号を入力: ");
        int n = scanner.nextInt();      // ここで「1」と改行のうち「1」だけ読む
        scanner.nextLine();
        System.out.print(n);   

        System.out.print("タイトルを入力: ");
        String title = scanner.nextLine();  // ここでさっきの改行だけ読んじゃう → 空文字
        System.out.print(title);

        scanner.close();
    }
}
