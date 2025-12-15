import java.util.ArrayList;
import java.util.Scanner;  // ← これ追加


public class TaskApp {
    public static void main(String[] args) {
        // ここに処理を書いていくよ
        ArrayList<Task> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

       while (true) {
            // ① タスク一覧を表示
            System.out.println("=== タスク一覧 ===");
            for (int i = 0; i < tasks.size(); i++) {
                Task t = tasks.get(i);
                t.printDetail((i + 1) + ". ");
            }
            System.out.println();

            // ② メニューを表示
            System.out.println("[1] タスクの完了/未完了を切り替え");
            System.out.println("[2] 新しいタスクを追加");
            System.out.println("[3] タスクを削除");
            System.out.println("[0] 終了");
            System.out.print("番号を選んでください: ");

            int command = scanner.nextInt();
            scanner.nextLine(); // ← Enterの改行を一回捨てる（ここ大事）

            if (command == 0) {
                System.out.println("終了します。おつかれさま！");
                break;
            } else if (command == 1) {
                // 完了フラグの切り替え
                System.out.print("切り替えたいタスク番号を入力してください: ");
                int n = scanner.nextInt();
                scanner.nextLine(); // ここでも改行を捨てる

                if (n < 1 || n > tasks.size()) {
                    System.out.println("その番号のタスクはありません…");
                    System.out.println();
                    continue;
                }

                Task target = tasks.get(n - 1);
                target.toggleDone();
                System.out.println("状態を切り替えました！");
                System.out.println();

            } else if (command == 2) {
                // 新しいタスクを追加
                System.out.print("新しいタスクのタイトルを入力してください: ");
                String title = scanner.nextLine(); // 1行まるごと読む

                if (title.length() == 0) {
                    System.out.println("タイトルが空なので追加をやめました。");
                } else {
                    tasks.add(new Task(title));
                    System.out.println("タスクを追加しました！");
                }
                System.out.println();

            } else if (command == 3) {
                // タスクが1件もない場合のチェック
                if (tasks.isEmpty()) {
                    System.out.println("削除できるタスクがありません…");
                    System.out.println();
                    continue;
                }

                System.out.print("削除したいタスク番号を入力してください: ");
                int index = scanner.nextInt();
                scanner.nextLine(); // 改行を捨てる

                // 範囲チェック（1〜tasks.size() 以外はNG）
                if (index < 1 || index > tasks.size()) {
                    System.out.println("その番号のタスクはありません…");
                    System.out.println();
                    continue;
                }

                // 実際に削除（0始まりなので index-1）
                Task removed = tasks.remove(index - 1);
                System.out.println("「" + removed.title + "」を削除しました。");
                System.out.println();

            }else {
                System.out.println("その番号のメニューはありません…");
                System.out.println();
            }
        }

        scanner.close();        
    }
}
