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
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("-> LỖI: Bạn phải nhập SỐ (1-6), vui lòng không gõ chữ!");
                continue;
            }

            switch (choice) {
                case 1:
                    handleAddProduct();
                    break;
                case 2:
                    handleUpdate();
                    break;
                case 3:
                    handleDelete();
                    break;
                case 4:
                    handleSearch();
                    break;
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

    // ==============================================================
    // CÁC HÀM XỬ LÝ CHỨC NĂNG RIÊNG BIỆT
    // ==============================================================

    private void handleAddProduct() {
        System.out.println("\n--- THÊM SẢN PHẨM MỚI ---");
        System.out.print("Nhập ID: ");
        String id = scanner.nextLine();

        System.out.print("Nhập Tên sản phẩm: ");
        String name = scanner.nextLine();

        // Sử dụng hàm Helper để nhập liệu an toàn
        double price = getValidDouble("Nhập Giá: ");
        int quantity = getValidInt("Nhập Số lượng: ");

        Product newProduct = new Product(id, name, price, quantity);

        try {
            productService.addProduct(newProduct);
            System.out.println("=> THÀNH CÔNG: Đã lưu sản phẩm!");
        } catch (InvalidProductException e) {
            System.err.println("=> LỖI NGHIỆP VỤ: " + e.getMessage());
        }
    }

    private void handleUpdate() {
        System.out.println("\n--- CẬP NHẬT SẢN PHẨM ---");
        System.out.print("Nhập ID sản phẩm cần sửa: ");
        String id = scanner.nextLine();

        System.out.print("Nhập Tên sản phẩm mới: ");
        String name = scanner.nextLine();

        double price = getValidDouble("Nhập Giá mới: ");
        int quantity = getValidInt("Nhập Số lượng mới: ");

        Product updatedProduct = new Product(id, name, price, quantity);

        try {
            productService.updateProduct(updatedProduct);
            System.out.println("=> THÀNH CÔNG: Đã cập nhật sản phẩm!");
        } catch (InvalidProductException e) {
            System.err.println("=> LỖI: " + e.getMessage());
        }
    }

    private void handleDelete() {
        System.out.println("\n--- XÓA SẢN PHẨM ---");
        System.out.print("Nhập ID sản phẩm cần xóa: ");
        String id = scanner.nextLine();

        try {
            productService.deleteProduct(id);
            System.out.println("=> THÀNH CÔNG: Đã xóa sản phẩm!");
        } catch (InvalidProductException e) {
            System.err.println("=> LỖI: " + e.getMessage());
        }
    }

    private void handleSearch() {
        System.out.println("\n--- TÌM KIẾM SẢN PHẨM ---");
        System.out.print("Nhập từ khóa tên sản phẩm: ");
        String keyword = scanner.nextLine();

        List<Product> list = productService.searchByName(keyword);

        if (list.isEmpty()) {
            System.out.println("=> Không tìm thấy sản phẩm nào khớp với từ khóa: '" + keyword + "'");
        } else {
            System.out.println("=> KẾT QUẢ TÌM KIẾM:");
            for (Product p : list) {
                System.out.println(p.toString());
            }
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

    // ==============================================================
    // CÁC HÀM HELPER: BẮT LỖI NHẬP LIỆU (EXCEPTION HANDLING)
    // ==============================================================

    // Hàm ép người dùng nhập đúng định dạng số thực (Double)
    private double getValidDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("-> LỖI ĐỊNH DẠNG: Vui lòng chỉ nhập số, không gõ chữ hay ký tự đặc biệt!");
            }
        }
    }

    // Hàm ép người dùng nhập đúng định dạng số nguyên (Integer)
    private int getValidInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("-> LỖI ĐỊNH DẠNG: Vui lòng chỉ nhập số nguyên!");
            }
        }
    }
}