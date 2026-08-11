package iterator;

/**
 * 本（Book）を表すクラスです。
 * 集合体に格納される1つつの要素となります。
 */
public class Book {
    private String name;

    public Book(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
