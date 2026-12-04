<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Order Placed</title>
</head>
<body>
	<h2>Order placed successfully!</h2>
	<p>Order ID: ${response.orderId}</p>
	<p>Customer: ${response.customerName}</p>
	<p>Status: ${response.orderStatus}</p>

	<a href="${pageContext.request.contextPath}/">Place another order</a>
	<br>
	<a href="${pageContext.request.contextPath}/track-order"> Track
		Order </a>
</body>
</html>