package model;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * LineItem = một dòng trong giỏ hàng: sản phẩm nào, số lượng bao nhiêu.
 */
public class LineItem implements Serializable {

    private Product product;
    private int quantity;

    public LineItem() {
    }

    public LineItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    /** Thành tiền của dòng = giá x số lượng */
    public double getTotal() {
        return product.getPrice() * quantity;
    }

    public String getTotalCurrencyFormat() {
        return NumberFormat.getCurrencyInstance(Locale.US).format(getTotal());
    }
}
