<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Place Order</title>
<style>
  body { font-family: Arial, sans-serif; background: #f2f5f9; margin: 0; }
  .box { width: 420px; margin: 40px auto; background: #fff; padding: 25px; border-radius: 8px; box-shadow: 0 2px 8px #ccc; }
  h2 { text-align: center; color: #1a3a63; }
  label { display: block; margin-top: 12px; font-weight: bold; }
  input, textarea { width: 100%; padding: 8px; margin-top: 4px; box-sizing: border-box; }
  button { margin-top: 18px; width: 100%; padding: 10px; background: #1a3a63; color: #fff; border: 0; border-radius: 4px; cursor: pointer; font-size: 15px; }
  button:hover { background: #274f88; }
  .error { background: #fde8e8; color: #b00020; padding: 10px; border-radius: 4px; margin-bottom: 10px; }
  .link { text-align: center; margin-top: 15px; }
</style>
</head>
<body>
<div class="box">
  <h2>Place Order</h2>

  <c:if test="${not empty errorMessage}">
    <div class="error">${errorMessage}</div>
  </c:if>

  <form:form method="post" modelAttribute="order">
    <label>Customer Name</label>
    <form:input path="customerName" />

    <label>Mobile Number</label>
    <form:input path="mobileNumber" maxlength="10" />

    <label>Product Name</label>
    <form:input path="productName" />

    <label>Quantity</label>
    <form:input path="quantity" type="number" />

    <label>Delivery Address</label>
    <form:textarea path="deliveryAddress" rows="3" />

    <button type="submit">Place Order</button>
  </form:form>

  <div class="link"><a href="track-order">Track an existing order</a></div>
</div>
</body>
</html>