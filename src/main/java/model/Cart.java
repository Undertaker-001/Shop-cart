package model;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Cart = giỏ hàng, là danh sách các LineItem.
 * Mỗi người dùng có 1 Cart riêng, lưu trong session.
 */
public class Cart implements Serializable {

    private final List<LineItem> items = new ArrayList<>();

    public List<LineItem> getItems() {
        return items;
    }

    /** Tìm dòng có mã sản phẩm = code, không có thì trả về null */
    private LineItem find(String code) {
        for (LineItem li : items) {
            if (li.getProduct().getCode().equals(code)) {
                return li;
            }
        }
        return null;
    }

    /**
     * Nút "Add To Cart": nếu sản phẩm đã có thì CỘNG THÊM số lượng,
     * chưa có thì thêm dòng mới.
     */
    public void addItem(Product product, int quantity) {
        LineItem existing = find(product.getCode());
        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + quantity);
        } else {
            items.add(new LineItem(product, quantity));
        }
    }

    /**
     * Nút "Update": ĐẶT số lượng mới. Số lượng = 0 nghĩa là xoá khỏi giỏ.
     */
    public void updateItem(String code, int quantity) {
        if (quantity <= 0) {
            removeItem(code);
            return;
        }
        LineItem existing = find(code);
        if (existing != null) {
            existing.setQuantity(quantity);
        }
    }

    /** Nút "Remove": xoá dòng có mã code */
    public void removeItem(String code) {
        items.removeIf(li -> li.getProduct().getCode().equals(code));
    }

    /** Dùng trong JSP: ${cart.empty} */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /** Tổng số món trong giỏ (cộng dồn số lượng) */
    public int getCount() {
        int count = 0;
        for (LineItem li : items) {
            count += li.getQuantity();
        }
        return count;
    }

    /** Tổng tiền cả giỏ */
    public double getTotal() {
        double total = 0;
        for (LineItem li : items) {
            total += li.getTotal();
        }
        return total;
    }

    public String getTotalCurrencyFormat() {
        return NumberFormat.getCurrencyInstance(Locale.US).format(getTotal());
    }
}
