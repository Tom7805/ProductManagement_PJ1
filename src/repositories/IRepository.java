package repositories;

import java.util.List;

public interface IRepository<T> {
    void add(T entity);           // Thêm mới

    List<T> getAll();             // Lấy danh sách

    void update(T entity);        // Cập nhật

    void delete(String id);       // Xóa theo ID

    T findById(String id);        // Tìm kiếm theo ID
}