package iterator;

/**
 * 数え上げ・走査を行うためのインターフェースです。
 * java.util.Iterator に似せた自作インターフェースです。
 * @param <E> 走査する要素の型
 */
public interface Iterator<E> {
    /**
     * 次の要素が存在するかどうかを判定します。
     * @return 存在する場合は true、存在しない場合は false
     */
    boolean hasNext();

    /**
     * 次の要素を取得し、内部のポインタ（カーソル）を1つ進めます。
     * @return 次の要素（E型）
     */
    E next();
}

