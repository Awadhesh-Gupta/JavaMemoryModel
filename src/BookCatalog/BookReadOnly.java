package BookCatalog;

public interface BookReadOnly {
    int getID();

    String getTitle();

    String getAuthor();

    String toString();

    void setPrice(Double price);
}
