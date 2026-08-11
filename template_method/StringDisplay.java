package template_method;

/**
 * 文字列を枠線付きで繰り返し表示する具象クラス（ConcreteClass）です。
 */
public class StringDisplay extends AbstractDisplay {
    private String string;
    private int width;

    /**
     * 表示対象の文字列を受け取り、その長さを保持するコンストラクタです。
     * @param string 表示する文字列
     */
    public StringDisplay(String string) {
        this.string = string;
        this.width = string.getBytes().length; // バイト数で文字列幅を取得
    }

    /**
     * 枠線の開始（上部枠線）を表示します。
     */
    @Override
    protected void open() {
        printLine();
    }

    /**
     * 文字列を "|" で挟んで1行表示します。
     */
    @Override
    protected void print() {
        System.out.println("|" + string + "|");
    }

    /**
     * 枠線の終了（下部枠線）を表示します。
     */
    @Override
    protected void close() {
        printLine();
    }

    /**
     * 枠線 ("+-------+") を表示するヘルパーメソッドです。
     */
    private void printLine() {
        System.out.print("+");
        for (int i = 0; i < width; i++) {
            System.out.print("-");
        }
        System.out.println("+");
    }
}
