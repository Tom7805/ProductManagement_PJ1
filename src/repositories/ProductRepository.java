package repositories;

import models.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository implements IRepository<Product> {

    // 1. Singleton Pattern: Đảm bảo chỉ có 1 instance duy nhất
    private static ProductRepository instance;
    private List<Product> products;
    private final String FILE_PATH = "products.txt"; // Tên file lưu trữ

    // Constructor private: Ngăn chặn việc dùng từ khóa 'new' từ bên ngoài
    private ProductRepository() {
        products = new ArrayList<>();
        loadFromFile(); // Tự động nạp dữ liệu từ file khi khởi tạo
    }

    // Hàm lấy instance (thể hiện) duy nhất của class
    public static ProductRepository getInstance() {
        if (instance == null) {
            instance = new ProductRepository();
        }
        return instance;
    }

    // 2. Logic Đọc File (Chuyển từng dòng String thành Object Product)
    private void loadFromFile() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return; // Nếu chưa có file thì bỏ qua

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|");
                if (data.length >= 4) {
                    // Dữ liệu trong file có dạng: Id|Name|Price|Quantity
                    Product p = new Product(data[0], data[1], Double.parseDouble(data[2]), Integer.parseInt(data[3]));
                    products.add(p);
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi đọc file dữ liệu: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Lỗi định dạng dữ liệu trong file.");
        }
    }

    // 3. Logic Ghi File (Chuyển Object Product thành String và lưu file)
    private void saveToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Product p : products) {
                // Nối các thuộc tính bằng dấu | để lưu
                String line = p.getId() + "|" + p.getName() + "|" + p.getPrice() + "|" + p.getQuantity();
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Lỗi khi ghi file dữ liệu: " + e.getMessage());
        }
    }

    // 4. Cài đặt các hàm từ IRepository
    @Override
    public void add(Product entity) {
        products.add(entity);
        saveToFile(); // Lưu lại file sau khi thêm
    }

    @Override
    public List<Product> getAll() {
        return products;
    }

    @Override
    public void update(Product entity) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(entity.getId())) {
                products.set(i, entity);
                saveToFile(); // Lưu lại file sau khi sửa
                return;
            }
        }
    }

    @Override
    public void delete(String id) {
        products.removeIf(p -> p.getId().equals(id));
        saveToFile(); // Lưu lại file sau khi xóa
    }

    @Override
    public Product findById(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null; // Không tìm thấy trả về null
    }
}