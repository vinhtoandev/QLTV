import java.util.Scanner;

public class QuanLyThuVien {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Thêm sách");
            System.out.println("2. Xem danh sách sách");
            System.out.println("3. Tìm sách theo tên");
            System.out.println("4. Mượn sách");
            System.out.println("5. Trả sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int luaChon = scanner.nextInt();
            scanner.nextLine(); // Xóa dòng mới

            if (luaChon == 0) {
                System.out.println("Chương trình kết thúc.");
                break;
            }

            switch (luaChon) {
                case 1:
                    System.out.print("Nhập ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nhập tên sách: ");
                    String title = scanner.nextLine();
                    System.out.print("Tác giả: ");
                    String author = scanner.nextLine();
                    Book newBook = new Book(id, title, author);
                    library.addBook(newBook);
                    System.out.println("==> Thêm sách thành công!");
                    break;
                case 2:
                    library.displayBooks();
                    break;
                case 3:
                    System.out.print("Nhập tên sách cần tìm: ");
                    String timTitle = scanner.nextLine();
                    Book foundBook = library.findBookByTitle(timTitle);
                    if (foundBook != null) {
                        System.out.println("Sách tìm thấy: " + foundBook);
                    } else {
                        System.out.println("Không tìm thấy sách.");
                    }
                    break;
                case 4:
                    System.out.print("Nhập ID sách cần mượn: ");
                    int borrowId = scanner.nextInt();
                    library.borrowBook(borrowId);
                    break;
                case 5:
                    System.out.print("Nhập ID sách cần trả: ");
                    int returnId = scanner.nextInt();
                    library.returnBook(returnId);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        }
        scanner.close();
    }
}