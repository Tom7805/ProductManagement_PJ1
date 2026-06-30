import models.Product;
import repositories.ProductRepository;
import services.InvalidProductException;
import services.ProductService;

public class Main {
    public static void main(String[] args) {
        // 1. Khởi tạo Repository và tiêm vào Service (Dependency Injection)
        ProductRepository repository = ProductRepository.getInstance();
        ProductService service = new ProductService(repository);

        System.out.println("--- BẮT ĐẦU KIỂM THỬ TẦNG SERVICE ---");

        try {
            // Ca Test 1: Thêm sản phẩm HỢP LỆ
            System.out.println("1. Đang thử thêm sản phẩm hợp lệ...");
            Product p1 = new Product("SP001", "Laptop Dell", 1500.0, 5);
            service.addProduct(p1);
            System.out.println("-> Thành công! Đã lưu sản phẩm.");

            // Ca Test 2: Thêm sản phẩm LỖI (Giá bị âm)
            System.out.println("\n2. Đang thử thêm sản phẩm lỗi (Giá âm)...");
            Product p2 = new Product("SP002", "Chuột Logitech", -50.0, 10);
            service.addProduct(p2); // Dòng này sẽ bị chặn lại và ném ra Exception
            System.out.println("-> Dòng này sẽ không bao giờ được in ra vì lỗi đã bị chặn.");

        } catch (InvalidProductException e) {
            // Bắt lỗi và in ra thông báo
            System.err.println("-> HỆ THỐNG ĐÃ BẮT ĐƯỢC LỖI: " + e.getMessage());
        }

        // In thử danh sách xem có đúng là sản phẩm lỗi đã bị chặn và không được lưu hay không
        System.out.println("\nDanh sách sản phẩm đang có trong hệ thống:");
        for (Product p : service.getAllProducts()) {
            System.out.println(p.toString());
        }
    }
}