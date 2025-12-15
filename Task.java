public class Task {
    String title;
    boolean done;

    // コンストラクタ（Taskを new するときに呼ばれる特別なメソッド）
    Task(String title) {
        this.title = title;
        this.done = false;
    }

    // 完了フラグを true ↔ false で切り替えるメソッド
    void toggleDone() {
        this.done = !this.done;
    }

    void ChangeTitle(String title) {
        this.title = title;
    }
    
    String getStatusText() {
        if (this.done) {
            return "完了！";
        } else {
            return "未完了";
        }
    }

    void printDetail(){
        System.out.println(this.title + " /" + getStatusText());
    }

    void printDetail(String addText){
        System.out.println(addText + this.title + " /" + getStatusText());
    }


}
