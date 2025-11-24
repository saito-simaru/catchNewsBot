class Task {
    String title;
    boolean done;
}

public class TaskSample {
    public static void main(String[] args) {
        Task t = new Task();
        t.title = "Javaの環境構築";
        t.done = false;

        System.out.println("タスク名: " + t.title);
        System.out.println("完了フラグ: " + t.done);
    }
}
