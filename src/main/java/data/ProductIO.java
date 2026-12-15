package data;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import model.Product;

/**
 * ProductIO: đọc danh sách sản phẩm từ file text.
 * Mỗi dòng trong file có dạng:  mã|mô tả|giá
 */
public class ProductIO {

    /** Đọc toàn bộ sản phẩm trong file */
    public static List<Product> getProducts(String filePath) {
        List<Product> products = new ArrayList<>();
        try {
            // Đọc tất cả các dòng, dùng UTF-8 để không lỗi tiếng Việt
            List<String> lines = Files.readAllLines(Path.of(filePath), StandardCharsets.UTF_8);
            for (String line : lines) {
                Product p = parseLine(line);
                if (p != null) {
                    products.add(p);
                }
            }
        } catch (IOException e) {
            System.err.println("Khong doc duoc file san pham: " + e.getMessage());
        }
        return products;
    }

    /** Tìm 1 sản phẩm theo mã, không thấy thì trả về null */
    public static Product getProduct(String code, String filePath) {
        if (code == null) {
            return null;
        }
        for (Product p : getProducts(filePath)) {
            if (p.getCode().equalsIgnoreCase(code.trim())) {
                return p;
            }
        }
        return null;
    }

    /** Tách 1 dòng thành Product. Dòng trống / sai định dạng -> null */
    private static Product parseLine(String line) {
        line = line.trim();
        if (line.isEmpty() || line.startsWith("#")) {   // bỏ dòng trống và dòng chú thích
            return null;
        }
        // "|" là ký tự đặc biệt trong regex nên phải viết "\\|"
        String[] parts = line.split("\\|");
        if (parts.length < 3) {
            return null;
        }
        try {
            double price = Double.parseDouble(parts[2].trim());
            return new Product(parts[0].trim(), parts[1].trim(), price);
        } catch (NumberFormatException e) {
            return null; // giá không phải số -> bỏ qua dòng này
        }
    }
}
