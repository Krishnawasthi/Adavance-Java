<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Placed</title>
<style>
  body { font-family: Arial, sans-serif; background: #f2f5f9; margin: 0; }
  .box { width: 420px; margin: 60px auto; background: #fff; padding: 30px; border-radius: 8px; box-shadow: 0 2px 8px #ccc; text-align: center; }
  h2 { color: #1b7a3d; }
  .id { font-size: 28px; font-weight: bold; color: #1a3a63; background: #e8f0fb; padding: 12px; border-radius: 6px; margin: 15px 0; }
  a { margin: 0 8px; }
</style>
</head>
<body>
<div class="box">
  <h2>Order placed successfully!</h2>
  <p>Your Order ID is</p>
  <div class="id">${orderId}</div>
  <p>Please save this ID to track your order.</p>
  <a href="place-order">Place another order</a> |
  <a href="track-order">Track an order</a>
</div>
</body>
</html>