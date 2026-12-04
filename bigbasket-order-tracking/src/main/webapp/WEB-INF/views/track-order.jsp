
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

        <label>Order ID:</label>
        <input type="number" name="orderId" min="1" required>

        <button type="submit">Track Order</button>
    </form>

    <p>${message}</p>

    <h3>Order Details</h3>
    <p>Order ID: ${order.orderId}</p>
    <p>Customer: ${order.customerName}</p>
    <p>Product: ${order.productName}</p>
    <p>Quantity: ${order.quantity}</p>
    <p>Order Date: ${order.orderDate}</p>
    <p>Status: ${order.orderStatus}</p>

    <a href="${pageContext.request.contextPath}/">Back to Home</a>

</body>
</html>
