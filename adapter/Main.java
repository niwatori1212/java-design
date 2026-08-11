package adapter;

/**
 * Adapter パターンの動作確認用メインクラスです。
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. 継承（クラス）による Adapter パターン ===");
        Print print1 = new PrintBannerInheritance("Hello Adapter (Inheritance)");
        print1.printWeak();
        print1.printStrong();

        System.out.println();

        System.out.println("=== 2. 委譲（インスタンス）による Adapter パターン ===");
        Banner banner = new Banner("Hello Adapter (Delegation)");
        Print print2 = new PrintBannerDelegation(banner);
        print2.printWeak();
        print2.printStrong();
    }
}
