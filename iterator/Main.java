package iterator;

/**
 * Iterator パターンの動作確認用メインクラスです。
 */
public class Main {
    public static void main(String[] args) {
        // 本棚の作成
        BookShelf bookShelf = new BookShelf();
        bookShelf.appendBook(new Book("Javaデザインパターン入門"));
        bookShelf.appendBook(new Book("Effective Java"));
        bookShelf.appendBook(new Book("Clean Code"));
        bookShelf.appendBook(new Book("Refactoring"));

        // Iterator を取得（ジェネリクス Iterator<Book> を使用）
        Iterator<Book> it = bookShelf.iterator();
        
        System.out.println("=== 本棚の本を一覧表示（Iteratorを使用） ===");
        while (it.hasNext()) {
            Book book = it.next(); // キャスト不要
            System.out.println("- " + book.getName());
        }
    }
}
