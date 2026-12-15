package model;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Product = một sản phẩm (một đĩa CD).
 * Đây là một JavaBean: có constructor rỗng + getter/setter,
 * nhờ vậy JSP có thể viết ${p.description} để gọi getDescription().
 * implements Serializable: vì đối tượng sẽ nằm trong session.
 */
public class Product implements Serializable {

    private String code;        // mã sản phẩm, vd "P01"
    private String description; // tên / mô tả
    private double price;       // giá

    public Product() {
    }

    public Product(String code, String description, double price) {
        this.code = code;
        this.description = description;
        this.price = price;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    /** Giá đã định dạng tiền, vd 14.95 -> "$14.95". Trong JSP: ${p.priceCurrencyFormat} */
    public String getPriceCurrencyFormat() {
        return NumberFormat.getCurrencyInstance(Locale.US).format(price);
    }
}
