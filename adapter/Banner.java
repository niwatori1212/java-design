package adapter;

/**
 * Adaptee (適合される側) クラス
 * 既に存在している、または提供されている文字列表示用のクラスです。
 */
public class Banner {
    private String string;

    public Banner(String string) {
        this.string = string;
    }

    public void showWithParen() {
        System.out.println("(" + string + ")");
    }

    public void showWithAster() {
        System.out.println("*" + string + "*");
    }
}
