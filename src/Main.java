import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Products manager = new Products();
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("=== PRODUCT MANAGEMENT SYSTEM ===");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát chương trình");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Nhập ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập giá: ");
                        double price = Double.parseDouble(sc.nextLine());
                        System.out.print("Nhập số lượng: ");
                        int quantity = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập danh mục: ");
                        String category = sc.nextLine();

                        manager.addProduct(new Product(id, name, price, quantity));
                        System.out.println("Thêm thành công!");
                        break;
                    case 2:
                        manager.displayProducts();
                        break;
                    case 3:
                        System.out.print("Nhập ID cần cập nhật: ");
                        int updateId = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập số lượng mới: ");
                        int newQty = Integer.parseInt(sc.nextLine());
                        manager.updateQuantity(updateId, newQty);
                        System.out.println("Cập nhật thành công");
                        break;
                    case 4:
                        manager.deleteOutOfStock();
                        break;
                    case 5:
                        System.out.println("Thoát");
                        break;
                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (InvalidProductException e) {
                System.err.println(e.getMessage());
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng chỉ nhập số!");
            } catch (Exception e) {
                System.err.println("Có lỗi xảy ra: " + e.getMessage());
            }
        } while (choice != 5);
    }
}