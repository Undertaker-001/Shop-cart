<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
  cart.jsp: trang giỏ hàng.
  "cart" nằm trong session (CartServlet đặt vào), EL tự tìm thấy.
  "message" (nếu có) là thông báo lỗi servlet đặt vào request.
--%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Giỏ hàng</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
<div class="container">
    <h1>Giỏ hàng của bạn</h1>

    <c:if test="${not empty message}">
        <p class="message"><c:out value="${message}"/></p>
    </c:if>

    <c:choose>
        <c:when test="${empty cart.items}">
            <p>Giỏ hàng đang trống.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>Số lượng</th>
                    <th>Sản phẩm</th>
                    <th class="right">Đơn giá</th>
                    <th class="right">Thành tiền</th>
                    <th></th>
                </tr>
                <c:forEach var="item" items="${cart.items}">
                    <tr>
                        <td>
                                <%-- Form cập nhật số lượng --%>
                            <form action="cart" method="post" class="inline">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>">
                                <input type="number" name="quantity" min="0" value="${item.quantity}">
                                <button type="submit">Cập nhật</button>
                            </form>
                        </td>
                        <td><c:out value="${item.product.description}"/></td>
                        <td class="right">${item.product.priceCurrencyFormat}</td>
                        <td class="right">${item.totalCurrencyFormat}</td>
                        <td>
                                <%-- Form xoá dòng --%>
                            <form action="cart" method="post">
                                <input type="hidden" name="action" value="remove">
                                <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>">
                                <button type="submit" class="danger">Xoá</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <tr class="total">
                    <td colspan="3" class="right">Tổng cộng:</td>
                    <td class="right">${cart.totalCurrencyFormat}</td>
                    <td></td>
                </tr>
            </table>
            <p class="hint">Nhập số lượng mới rồi bấm <b>Cập nhật</b>. Nhập 0 để xoá sản phẩm.</p>
        </c:otherwise>
    </c:choose>

    <div class="actions">
        <form action="cart" method="post">
            <input type="hidden" name="action" value="shop">
            <button type="submit">Tiếp tục mua hàng</button>
        </form>
        <c:if test="${not empty cart.items}">
            <form action="cart" method="post">
                <input type="hidden" name="action" value="checkout">
                <button type="submit" class="primary">Thanh toán</button>
            </form>
        </c:if>
    </div>
</div>
</body>
</html>
