package ui;

import models.Product;
import repositories.ProductRepository;
import services.InvalidProductException;
import services.ProductService;

import java.util.List;
import java.util.Scanner;

public class UIHandler {
    private Scanner scanner = new Scanner(System.in);
    private ProductService productService;

    // Constructor: Khởi tạo Service ngay khi bật UI
    public UIHandler() {
        ProductRepository repository = ProductRepository.getInstance();
        this.productService = new ProductService(repository);
    }

    public void start() {
        while (true) {
            System.out.println("\n====================================");
            System.out.println("--- HỆ THỐNG QUẢN LÝ SẢN PHẨM ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Cập nhật sản phẩm");
            System.out.println("3. Xóa sản phẩm");
            System.out.println("4. Tìm kiếm sản phẩm");
            System.out.println("5. Xem danh sách sản phẩm");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng (1-6): ");

            int choice = -1;
            try {
                // BẮT ĐẦU TASK 5: Bọc try-catch để ép ép kiểu an toàn
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("-> LỖI: Bạn phải nhập SỐ (1-6), vui lòng không gõ chữ!");
                continue; // Lệnh continue này an toàn vì nó nằm trong while(true)
            }

            switch (choice) {
                case 1:
                    handleAddProduct();
                    break;
                case 2: System.out.println(">> Đang phát triển..."); break;
                case 3: System.out.println(">> Đang phát triển..."); break;
                case 4: System.out.println(">> Đang phát triển..."); break;
                case 5:
                    handleShowAll();
                    break;
                case 6:
                    System.out.println("Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    // --- CÁC HÀM XỬ LÝ CHỨC NĂNG RIÊNG BIỆT ---

    private void handleAddProduct() {
        System.out.println("\n--- THÊM SẢN PHẨM MỚI ---");
        System.out.print("Nhập ID: ");
        String id = scanner.nextLine();

        System.out.print("Nhập Tên sản phẩm: ");
        String name = scanner.nextLine();

        System.out.print("Nhập Giá: ");
        double price = scanner.nextDouble();

        System.out.print("Nhập Số lượng: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // Dọn rác phím Enter

        Product newProduct = new Product(id, name, price, quantity);

        try {
            // Ném dữ liệu sang Service để kiểm duyệt và lưu
            productService.addProduct(newProduct);
            System.out.println("=> THÀNH CÔNG: Đã lưu sản phẩm!");
        } catch (InvalidProductException e) {
            System.err.println("=> LỖI: " + e.getMessage());
        }
    }

    private void handleShowAll() {
        System.out.println("\n--- DANH SÁCH SẢN PHẨM ---");
        List<Product> list = productService.getAllProducts();

        if (list.isEmpty()) {
            System.out.println("Hệ thống hiện chưa có sản phẩm nào.");
        } else {
            for (Product p : list) {
                System.out.println(p.toString());
            }
        }
    }
}