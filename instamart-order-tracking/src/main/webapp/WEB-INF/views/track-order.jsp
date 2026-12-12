<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Track Order</title>
<style>
  body { font-family: Arial, sans-serif; background: #f2f5f9; margin: 0; }
  .box { width: 460px; margin: 40px auto; background: #fff; padding: 25px; border-radius: 8px; box-shadow: 0 2px 8px #ccc; }
  h2 { text-align: center; color: #1a3a63; }
  label { font-weight: bold; }
  input { width: 100%; padding: 8px; margin-top: 4px; box-sizing: border-box; }
  button { margin-top: 14px; width: 100%; padding: 10px; background: #1a3a63; color: #fff; border: 0; border-radius: 4px; cursor: pointer; font-size: 15px; }
  button:hover { background: #274f88; }
  .error { background: #fde8e8; color: #b00020; padding: 10px; border-radius: 4px; margin-top: 15px; }
  table { width: 100%; border-collapse: collapse; margin-top: 20px; }
  th, td { text-align: left; padding: 8px; border-bottom: 1px solid #e0e0e0; }
  th { width: 40%; background: #f2f5f9; }
  .status { font-weight: bold; color: #1b7a3d; }
  .link { text-align: center; margin-top: 15px; }
</style>
</head>
<body>
<div class="box">
  <h2>Track Order</h2>

  <form method="post" action="track-order">
    <label>Enter Order ID</label>
    <input type="text" name="orderId" placeholder="e.g. ORD1001" required>
    <button type="submit">Track</button>
  </form>

  <c:if test="${not empty errorMessage}">
    <div class="error">${errorMessage}</div>
  </c:if>

  <c:if test="${not empty order}">
    <table>
      <tr><th>Order ID</th><td>${order.orderId}</td></tr>
      <tr><th>Customer Name</th><td>${order.customerName}</td></tr>
      <tr><th>Mobile Number</th><td>${order.mobileNumber}</td></tr>
      <tr><th>Product Name</th><td>${order.productName}</td></tr>
      <tr><th>Quantity</th><td>${order.quantity}</td></tr>
      <tr><th>Delivery Address</th><td>${order.deliveryAddress}</td></tr>
      <tr><th>Order Date</th><td>${order.orderDate}</td></tr>
      <tr><th>Order Status</th><td class="status">${order.orderStatus}</td></tr>
    </table>
  </c:if>

  <div class="link"><a href="place-order">Place a new order</a></div>
</div>
</body>
</html>