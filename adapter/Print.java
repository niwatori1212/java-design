package adapter;

/**
 * Target (対象) インターフェース
 * クライアント (Main) が必要としているメソッドを定義します。
 */
public interface Print {
    /**
     * 文字列を弱めて（例：括弧付きで）表示します。
     */
    void printWeak();

    /**
     * 文字列を強めて（例：アスタリスク付きで）表示します。
     */
    void printStrong();
}
