package services;

import models.Product;
import repositories.IRepository;

import java.util.ArrayList;
import java.util.List;

public class ProductService {

    private IRepository<Product> repository;

    public ProductService(IRepository<Product> repository) {
        this.repository = repository;
    }

    private void validateProductData(Product product) throws InvalidProductException {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new InvalidProductException("Lỗi: Tên sản phẩm không được để trống!");
        }
        if (product.getPrice() <= 0) {
            throw new InvalidProductException("Lỗi: Giá sản phẩm bắt buộc phải lớn hơn 0!");
        }
        if (product.getQuantity() < 0) {
            throw new InvalidProductException("Lỗi: Số lượng sản phẩm không hợp lệ (không được âm)!");
        }
    }

    public void addProduct(Product product) throws InvalidProductException {
        validateProductData(product);
        repository.add(product);
    }

    public List<Product> getAllProducts() {
        return repository.getAll();
    }

    public void updateProduct(Product product) throws InvalidProductException {
        validateProductData(product);
        Product existingProduct = repository.findById(product.getId());
        if (existingProduct == null) {
            throw new InvalidProductException("Lỗi: Không tìm thấy sản phẩm có ID [" + product.getId() + "] để cập nhật!");
        }
        repository.update(product);
    }

    public void deleteProduct(String id) throws InvalidProductException {
        Product existingProduct = repository.findById(id);
        if (existingProduct == null) {
            throw new InvalidProductException("Lỗi: Không tìm thấy sản phẩm có ID [" + id + "] để xóa!");
        }
        repository.delete(id);
    }

    public List<Product> searchByName(String keyword) {
        List<Product> result = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();

        for (Product p : repository.getAll()) {
            if (p.getName().toLowerCase().contains(lowerKeyword)) {
                result.add(p);
            }
        }
        return result;
    }
}