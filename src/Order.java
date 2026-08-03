import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private List<Product> products;

    public Order() {
        this.products = new ArrayList<>();
    }

    public Order(int orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>();
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public List<Product> getProducts() {
        return products;
    }

    // Thêm sản phẩm vào đơn hàng
    public void addProduct(Product product) {
        this.products.add(product);
    }

    // Tính tổng tiền đơn hàng bằng Stream/Collection
    public double getTotalAmount() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Mã đơn hàng (ID): ").append(orderId).append("\n");
        sb.append("Danh sách sản phẩm trong đơn:\n");
        if (products.isEmpty()) {
            sb.append("  (Chưa có sản phẩm nào)\n");
        } else {
            for (Product p : products) {
                sb.append("  - ").append(p).append("\n");
            }
        }
        sb.append("Tổng tiền: ").append(String.format("%,.0f", getTotalAmount())).append(" VNĐ");
        return sb.toString();
    }
}