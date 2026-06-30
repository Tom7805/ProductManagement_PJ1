package services;

// Kế thừa class Exception của Java để tạo ra một loại lỗi riêng của dự án
public class InvalidProductException extends Exception {
    public InvalidProductException(String message) {
        super(message);
    }
}