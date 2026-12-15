<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%--
  index.jsp: trang danh sách sản phẩm.
  Danh sách "products" do CartServlet đưa vào request (action=shop).
  Nếu người dùng mở thẳng trang này (chưa qua servlet) thì products == null
  -> chuyển hướng về servlet để nạp dữ liệu.
  (Dùng "== null" chứ không dùng "empty": nếu file rỗng, list rỗng
   sẽ làm "empty" đúng mãi và bị chuyển hướng vô tận.)
--%>
<c:if test="${products == null}">
    <c:redirect url="/cart?action=shop"/>
</c:if>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Cửa hàng CD</title>
    <link rel="stylesheet" href="styles.css">
</head>
<body>
<div class="container">
    <div class="header">
        <h1>Cửa hàng CD</h1>
        <%-- Link xem giỏ, hiện số món đang có --%>
        <a class="cart-link" href="cart?action=view">Giỏ hàng (${cart.count})</a>
    </div>

    <c:choose>
        <c:when test="${empty products}">
            <p class="message">Chưa có sản phẩm nào.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>Mã</th>
                    <th>Sản phẩm</th>
                    <th class="right">Giá</th>
                    <th></th>
                </tr>
                    <%-- Lặp qua từng sản phẩm; c:out tự escape HTML để chống XSS --%>
                <c:forEach var="p" items="${products}">
                    <tr>
                        <td><c:out value="${p.code}"/></td>
                        <td><c:out value="${p.description}"/></td>
                        <td class="right">${p.priceCurrencyFormat}</td>
                        <td>
                            <form action="cart" method="post">
                                <input type="hidden" name="action" value="add">
                                <input type="hidden" name="productCode" value="<c:out value='${p.code}'/>">
                                <button type="submit">Thêm vào giỏ</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
