<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Track Order</title>
</head>
<body>

    <h2>Track Your Order</h2>

    <form action="${pageContext.request.contextPath}/track-order"
          method="post">

        Order ID:
        <input type="number" name="orderId" required>

        <button type="submit">Track Order</button>
    </form>

    <p>${message}</p>

    <c:if test="${not empty order}">
        <h3>Order Details</h3>
        <p>Order ID: ${order.orderId}</p>
        <p>Customer: ${order.customerName}</p>
        <p>Product: ${order.productName}</p>
        <p>Quantity: ${order.quantity}</p>
        <p>Order Date: ${order.orderDate}</p>
        <p>Status: ${order.orderStatus}</p>
    </c:if>

    <a href="${pageContext.request.contextPath}/">Back to Home</a>

</body>
</html>