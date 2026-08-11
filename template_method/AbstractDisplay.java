package template_method;

/**
 * 処理の枠組み（アルゴリズムのスケルトン）を定義する抽象クラス（AbstractClass）です。
 * 具象サブクラスで実装される抽象メソッド open(), print(), close() を用いて、
 * 一連の流れを制御する template method である display() メソッドを定義します。
 */
public abstract class AbstractDisplay {
    /**
     * 表示処理を開始します（サブクラスで具象処理を定義）。
     */
    protected abstract void open();

    /**
     * 表示処理を行います（サブクラスで具象処理を定義）。
     */
    protected abstract void print();

    /**
     * 表示処理を終了します（サブクラスで具象処理を定義）。
     */
    protected abstract void close();

    /**
     * 一連の表示処理を実行する Template Method です。
     * サブクラスでアルゴリズムの流れを変更されないよう final で宣言しています。
     */
    public final void display() {
        open();
        for (int i = 0; i < 5; i++) {
            print();
        }
        close();
    }
}
