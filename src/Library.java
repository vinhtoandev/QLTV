import java.util.ArrayList;

class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("Thư viện chưa có sách.");
            return;
        }
        System.out.println("Danh sách sách:");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public Book findBookByTitle(String title) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public void borrowBook(int id) {
        Book book = findBookById(id);
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            System.out.println("Mượn sách thành công!");
        } else if (book == null) {
            System.out.println("Không tìm thấy sách với ID này.");
        } else {
            System.out.println("Sách đang được mượn.");
        }
    }

    public void returnBook(int id) {
        Book book = findBookById(id);
        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            System.out.println("Trả sách thành công!");
        } else if (book == null) {
            System.out.println("Không tìm thấy sách với ID này.");
        } else {
            System.out.println("Sách đã có sẵn.");
        }
    }
}
