<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Place Order</title>
</head>
<body>
    <h2>Place Order</h2>

    <form action="${pageContext.request.contextPath}/place-order" method="post">
        Customer Name: <input type="text" name="customerName" required><br><br>
        Mobile Number: <input type="text" name="mobileNumber" required><br><br>
        Product Name: <input type="text" name="productName" required><br><br>
        Quantity: <input type="number" name="quantity" min="1" required><br><br>
        Delivery Address: <textarea name="deliveryAddress" required></textarea><br><br>

        <button type="submit">Place Order</button>
    </form>
</body>
</html>