<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
  checkout.jsp: trang xác nhận đơn hàng.
  "order" là giỏ hàng servlet đưa vào request trước khi xoá khỏi session.
--%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đặt hàng thành công</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
<div class="container">
    <h1>Cảm ơn bạn đã đặt hàng!</h1>
    <p>Đơn hàng gồm ${order.count} sản phẩm:</p>
    <ul>
        <c:forEach var="item" items="${order.items}">
            <li>${item.quantity} x <c:out value="${item.product.description}"/> = ${item.totalCurrencyFormat}</li>
        </c:forEach>
    </ul>
    <p class="total-line">Tổng tiền: <b>${order.totalCurrencyFormat}</b></p>

    <form action="cart" method="post">
        <input type="hidden" name="action" value="shop">
        <button type="submit">Tiếp tục mua hàng</button>
    </form>
</div>
</body>
</html>
