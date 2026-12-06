```java
import java.util.*;
import java.io.*;
import java.util.concurrent.*;

interface 管理可能 {
    void 登録する();
    void 情報を表示する();
}

// Student class
class 学生 implements 管理可能 {

    private int 学生番号;
    private String 名前;
    private double 成績;

    public 学生(int 学生番号, String 名前, double 成績) {
        this.学生番号 = 学生番号;
        this.名前 = 名前;
        this.成績 = 成績;
    }

    @Override
    public void 登録する() {
        System.out.println(名前 + " を登録しました！");
    }

    @Override
    public void 情報を表示する() {
        System.out.println("学生番号: " + 学生番号);
        System.out.println("名前: " + 名前);
        System.out.println("成績: " + 成績);
    }

    public double 成績を取得する() {
        return 成績;
    }
}

// Generic class
class データ管理<T> {

    private List<T> データ = new ArrayList<>();

    public void 追加する(T 項目) {
        データ.add(項目);
    }

    public List<T> 取得する() {
        return データ;
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        Scanner 入力 = new Scanner(System.in);

        データ管理<学生> 学生管理 = new データ管理<>();

        System.out.println("===== 学生管理システム =====");

        学生管理.追加する(new 学生(101, "太郎", 92.5));
        学生管理.追加する(new 学生(102, "花子", 88.0));
        学生管理.追加する(new 学生(103, "次郎", 95.5));

        ExecutorService 実行サービス =
                Executors.newFixedThreadPool(2);

        for (学生 生徒 : 学生管理.取得する()) {

            実行サービス.submit(() -> {
                生徒.登録する();
                生徒.情報を表示する();
                System.out.println("----------------");
            });
        }

        実行サービス.shutdown();

        try {
            実行サービス.awaitTermination(
                    5, TimeUnit.SECONDS);

            System.out.println("すべての処理が完了しました！");

        } catch (InterruptedException エラー) {

            System.out.println("エラーが発生しました！");
            Thread.currentThread().interrupt();
        }

        入力.close();
    }
}
```