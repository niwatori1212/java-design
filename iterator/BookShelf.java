package iterator;

import java.util.ArrayList;
import java.util.List;

/**
 * 本棚を表すクラスです。 Aggregate インターフェースを実装しています。
 */
public class BookShelf implements Aggregate<Book> {
    private List<Book> books;

    public BookShelf() {
        this.books = new ArrayList<>();
    }

    public Book getBookAt(int index) {
        return books.get(index);
    }

    public void appendBook(Book book) {
        books.add(book);
    }

    public int getLength() {
        return books.size();
    }

    /**
     * BookShelf 専用の Iterator インスタンスを生成して返します。
     */
    @Override
    public Iterator<Book> iterator() {
        return new BookShelfIterator(this);
    }
}
