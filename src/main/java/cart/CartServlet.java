package cart;

import data.ProductIO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import model.Cart;
import model.Product;

/**
 * CartServlet = Controller trong mô hình MVC.
 * Mọi form trong các trang JSP đều gửi về "/cart" kèm tham số action:
 *   shop     -> hiện danh sách sản phẩm
 *   add      -> thêm sản phẩm vào giỏ
 *   update   -> đổi số lượng
 *   remove   -> xoá khỏi giỏ
 *   view     -> xem giỏ
 *   checkout -> thanh toán
 */
@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final String PRODUCT_FILE = "/WEB-INF/products.txt";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response); // GET và POST xử lý giống nhau
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null) {
            action = "shop";
        }

        // Đường dẫn thật của file products.txt trên ổ đĩa của server
        String path = getServletContext().getRealPath(PRODUCT_FILE);

        // Lấy giỏ hàng trong session; chưa có thì tạo mới
        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String url; // trang JSP sẽ hiển thị

        switch (action) {
            case "add": {
                Product product = ProductIO.getProduct(request.getParameter("productCode"), path);
                if (product != null) {
                    cart.addItem(product, 1);
                }
                url = "/cart.jsp";
                break;
            }
            case "update": {
                String code = request.getParameter("productCode");
                int quantity = parseQuantity(request.getParameter("quantity"));
                if (quantity < 0) {
                    request.setAttribute("message", "Số lượng phải là số nguyên không âm.");
                } else {
                    cart.updateItem(code, quantity);
                }
                url = "/cart.jsp";
                break;
            }
            case "remove":
                cart.removeItem(request.getParameter("productCode"));
                url = "/cart.jsp";
                break;
            case "view":
                url = "/cart.jsp";
                break;
            case "checkout":
                if (cart.isEmpty()) {
                    request.setAttribute("message", "Giỏ hàng đang trống, chưa thể thanh toán.");
                    url = "/cart.jsp";
                } else {
                    // Đưa giỏ vào request để trang checkout hiện tổng tiền,
                    // rồi xoá giỏ khỏi session (mua xong thì giỏ trống lại)
                    request.setAttribute("order", cart);
                    session.removeAttribute("cart");
                    url = "/checkout.jsp";
                }
                break;
            case "shop":
            default: {
                List<Product> products = ProductIO.getProducts(path);
                request.setAttribute("products", products);
                url = "/index.jsp";
                break;
            }
        }

        // forward: chuyển request sang trang JSP (URL trên trình duyệt không đổi)
        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    /** Chuyển chuỗi sang số; nếu không phải số thì trả về -1 (coi là lỗi) */
    private int parseQuantity(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException | NullPointerException e) {
            return -1;
        }
    }
}
