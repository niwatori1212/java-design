package adapter;

/**
 * Adapter (適合者) クラス：委譲（インスタンスによる Adapter）パターン
 * Print インターフェースを実装し、内部で Banner インスタンスに処理を委譲（Delegate）します。
 */
public class PrintBannerDelegation implements Print {
    private Banner banner;

    public PrintBannerDelegation(Banner banner) {
        this.banner = banner;
    }

    @Override
    public void printWeak() {
        banner.showWithParen();
    }

    @Override
    public void printStrong() {
        banner.showWithAster();
    }
}
