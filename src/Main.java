import java.util.*;

public class Main {
    private static List<Product> productList = new ArrayList<>();
    private static Map<String, Order> orderMap = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n================== MENU ==================");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn hàng");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.println("==========================================");
            System.out.print("Lựa chọn của bạn: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    addProductUI();
                    break;
                case 2:
                    removeProductUI();
                    break;
                case 3:
                    displayProducts();
                    break;
                case 4:
                    createOrderUI();
                    break;
                case 5:
                    addProductToOrderUI();
                    break;
                case 6:
                    displayOrderUI();
                    break;
                case 0:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
                    break;
            }
        }
    }

    // 1. Thêm sản phẩm
    private static void addProductUI() {
        try {
            System.out.print("Nhập ID sản phẩm: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            // Kiểm tra trùng ID
            for (Product p : productList) {
                if (p.getId() == id) {
                    System.out.println("Lỗi: ID sản phẩm đã tồn tại!");
                    return;
                }
            }

            System.out.print("Nhập tên sản phẩm: ");
            String name = scanner.nextLine().trim();

            System.out.print("Nhập giá sản phẩm: ");
            double price = Double.parseDouble(scanner.nextLine().trim());

            // Throw Custom Exception nếu giá <= 0
            if (price <= 0) {
                throw new InvalidPriceException("Giá sản phẩm phải lớn hơn 0!");
            }

            productList.add(new Product(id, name, price));
            System.out.println("Thêm sản phẩm thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Dữ liệu ID hoặc giá nhập vào không hợp lệ!");
        } catch (InvalidPriceException e) {
            System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
        }
    }

    // 2. Xóa sản phẩm theo ID
    private static void removeProductUI() {
        try {
            if (productList.isEmpty()) {
                System.out.println("Danh sách sản phẩm trống!");
                return;
            }

            System.out.print("Nhập ID sản phẩm cần xóa: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            boolean removed = false;
            for (int i = 0; i < productList.size(); i++) {
                if (productList.get(i).getId() == id) {
                    productList.remove(i);
                    removed = true;
                    System.out.println("Xóa sản phẩm thành công!");
                    break;
                }
            }

            // Throw Custom Exception nếu không tìm thấy ID
            if (!removed) {
                throw new ProductNotFoundException("Sản phẩm có ID " + id + " không tồn tại trong hệ thống!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: ID phải là số nguyên!");
        } catch (ProductNotFoundException e) {
            System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
        }
    }

    // 3. Hiển thị danh sách sản phẩm
    private static void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Danh sách sản phẩm hiện đang trống.");
            return;
        }
        System.out.println("=== DANH SÁCH SẢN PHẨM ===");
        for (Product p : productList) {
            System.out.println(p);
        }
    }

    // 4. Tạo đơn hàng
    private static void createOrderUI() {
        try {
            System.out.print("Nhập mã đơn hàng (ví dụ: ORD01): ");
            String orderCode = scanner.nextLine().trim();

            if (orderMap.containsKey(orderCode)) {
                System.out.println("Lỗi: Mã đơn hàng này đã tồn tại!");
                return;
            }

            System.out.print("Nhập ID số của đơn hàng (số nguyên): ");
            int orderId = Integer.parseInt(scanner.nextLine().trim());

            Order order = new Order(orderId);
            orderMap.put(orderCode, order);
            System.out.println("Tạo đơn hàng '" + orderCode + "' thành công!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: ID đơn hàng phải là số nguyên!");
        }
    }

    // 5. Thêm sản phẩm vào đơn hàng
    private static void addProductToOrderUI() {
        try {
            System.out.print("Nhập mã đơn hàng cần thêm sản phẩm: ");
            String orderCode = scanner.nextLine().trim();

            Order order = orderMap.get(orderCode);
            if (order == null) {
                throw new OrderNotFoundException("Đơn hàng với mã '" + orderCode + "' không tồn tại!");
            }

            System.out.print("Nhập ID sản phẩm cần thêm vào đơn: ");
            int productId = Integer.parseInt(scanner.nextLine().trim());

            Product foundProduct = null;
            for (Product p : productList) {
                if (p.getId() == productId) {
                    foundProduct = p;
                    break;
                }
            }

            if (foundProduct == null) {
                throw new ProductNotFoundException("Không tìm thấy sản phẩm có ID " + productId + "!");
            }

            order.addProduct(foundProduct);
            System.out.println("Đã thêm sản phẩm '" + foundProduct.getName() + "' vào đơn hàng '" + orderCode + "'!");

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: ID sản phẩm phải là số nguyên!");
        } catch (OrderNotFoundException | ProductNotFoundException e) {
            System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
        }
    }

    // 6. Hiển thị đơn hàng
    private static void displayOrderUI() {
        try {
            System.out.print("Nhập mã đơn hàng cần hiển thị: ");
            String orderCode = scanner.nextLine().trim();

            Order order = orderMap.get(orderCode);
            if (order == null) {
                throw new OrderNotFoundException("Đơn hàng với mã '" + orderCode + "' không tồn tại!");
            }

            System.out.println("\n=== THÔNG TIN ĐƠN HÀNG [" + orderCode + "] ===");
            System.out.println(order);

        } catch (OrderNotFoundException e) {
            System.out.println("Lỗi nghiệp vụ: " + e.getMessage());
        }
    }
}