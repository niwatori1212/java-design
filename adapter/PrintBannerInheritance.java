package adapter;

/**
 * Adapter (適合者) クラス：継承（クラスによる Adapter）パターン
 * Banner クラスを継承し、Print インターフェースを実装することで、
 * Print インターフェースのメソッドを Banner のメソッドで実現します。
 */
public class PrintBannerInheritance extends Banner implements Print {

    public PrintBannerInheritance(String string) {
        super(string);
    }

    @Override
    public void printWeak() {
        showWithParen();
    }

    @Override
    public void printStrong() {
        showWithAster();
    }
}
