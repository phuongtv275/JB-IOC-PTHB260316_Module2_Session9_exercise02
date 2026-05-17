import model.Book;

public class Main {
    public static void main(String[] args) {
        // 1. Tạo 3 object Book với các thông tin khác nhau
        Book book1 = new Book("Java", "James", 100.0);
        Book book2 = new Book("Python", "Guido", 120.0);
        Book book3 = new Book("C++", "Bjarne", 150.0);

        // 2. Tạo một mảng Book[] để lưu các cuốn sách
        Book[] books = {book1, book2, book3};

        // 3. In tiêu đề và duyệt danh sách
        System.out.println("LIST OF BOOKS");

        // Sử dụng vòng lặp for-each để duyệt qua từng object trong mảng
        for (Book b : books) {
            b.printInfo();
        }
    }
}
