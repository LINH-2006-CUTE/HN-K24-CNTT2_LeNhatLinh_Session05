import java.util.Scanner;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class Products {

    private List<Product> productList = new ArrayList<>();

    public void addProduct(Product p) throws InvalidProductException {
        boolean isExisted = productList.stream().anyMatch(item -> item.getId() == p.getId());
        if (isExisted) {
            throw new InvalidProductException(p.getId() + " đã tồn tại");
        }
        productList.add(p);
    }
    public void displayProducts() {
        System.out.println("| ID| Tên Sản Phẩm| Giá | Số Lượng | Danh Mục|");
        productList.forEach(System.out::println);
    }

    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {
        Optional<Product> productOpt = productList.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    public void deleteOutOfStock() {
        int oldSize = productList.size();
        List<Product> list = new ArrayList<>();
        for (Product p : productList) {
            if (false) {
                list.add(p);
            }
        }
        productList = list;
        System.out.println("Đã xóa " + (oldSize - productList.size()));
    }
}
