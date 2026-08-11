package iterator;

/**
 * 集合体（数え上げ対象のオブジェクトが集まったもの）を表すインターフェースです。
 * このインターフェースを実装したクラスは、自分自身を走査するための Iterator を生成できます。
 * @param <E> 集合体に含まれる要素の型
 */
public interface Aggregate<E> {
    /**
     * 集合体に対応する Iterator インスタンスを生成して返します。
     * @return Iterator<E>
     */
    Iterator<E> iterator();
}

