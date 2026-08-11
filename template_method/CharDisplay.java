package template_method;

/**
 * 単一文字を繰り返し表示する具象クラス（ConcreteClass）です。
 */
public class CharDisplay extends AbstractDisplay {
    private char ch;

    /**
     * 表示対象の文字を受け取るコンストラクタです。
     * @param ch 表示する文字
     */
    public CharDisplay(char ch) {
        this.ch = ch;
    }

    /**
     * 開始文字列 "<<" を表示します。
     */
    @Override
    protected void open() {
        System.out.print("<<");
    }

    /**
     * 文字を1回表示します。
     */
    @Override
    protected void print() {
        System.out.print(ch);
    }

    /**
     * 終了文字列 ">>" と改行を表示します。
     */
    @Override
    protected void close() {
        System.out.println(">>");
    }
}
