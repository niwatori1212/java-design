package template_method;

/**
 * Template Method パターンの動作確認用メインクラスです。
 */
public class Main {
    public static void main(String[] args) {
        // 'H' を持った CharDisplay のインスタンスを作成
        AbstractDisplay d1 = new CharDisplay('H');

        // "Hello, Template Method Pattern." を持った StringDisplay のインスタンスを作成
        AbstractDisplay d2 = new StringDisplay("Hello, Template Method Pattern.");

        System.out.println("=== 1. CharDisplay の実行 ===");
        d1.display();

        System.out.println();

        System.out.println("=== 2. StringDisplay の実行 ===");
        d2.display();
    }
}
