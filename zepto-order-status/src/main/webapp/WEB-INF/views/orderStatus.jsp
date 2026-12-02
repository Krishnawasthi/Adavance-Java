
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Zepto - Order Status</title>

<style>

* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: Arial, sans-serif;
}

body {
    background: linear-gradient(135deg, #f3e8ff, #ffffff);
    min-height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
    padding: 20px;
}

.container {
    width: 480px;
    max-width: 100%;
    background: white;
    padding: 35px;
    border-radius: 18px;
    box-shadow: 0 8px 30px rgba(70, 30, 120, 0.15);
}

.logo {
    text-align: center;
    font-size: 36px;
    font-weight: bold;
    color: #6c2bd9;
    margin-bottom: 25px;
}

.logo span {
    color: #ff4081;
}

.success-icon {
    width: 65px;
    height: 65px;
    background: #e7f9ed;
    color: #16a34a;
    border-radius: 50%;
    display: flex;
    justify-content: center;
    align-items: center;
    font-size: 35px;
    margin: 0 auto 15px;
}

h2 {
    text-align: center;
    color: #252033;
    margin-bottom: 10px;
    font-size: 22px;
}

.message {
    text-align: center;
    color: #777;
    font-size: 14px;
    margin-bottom: 28px;
}

.section-title {
    font-size: 17px;
    color: #333;
    margin-bottom: 18px;
}

.order-card {
    background: #faf8ff;
    border: 1px solid #eee5ff;
    border-radius: 12px;
    padding: 20px;
}

.order-row {
    display: flex;
    justify-content: space-between;
    align-items: center;
    gap: 12px;
    padding: 13px 0;
    border-bottom: 1px solid #eee8f5;
    font-size: 14px;
}

.order-row:last-child {
    border-bottom: none;
}

.label {
    color: #777;
}

.value {
    color: #292333;
    font-weight: bold;
    text-align: right;
    overflow-wrap: anywhere;
}

.status {
    background: #dcfce7;
    color: #15803d;
    padding: 6px 12px;
    border-radius: 20px;
    font-size: 12px;
    font-weight: bold;
}

.payment {
    background: #e9ddff;
    color: #6c2bd9;
    padding: 6px 12px;
    border-radius: 20px;
    font-size: 12px;
    font-weight: bold;
}

.footer {
    text-align: center;
    color: #999;
    font-size: 12px;
    margin-top: 25px;
}

</style>
</head>

<body>

<div class="container">

    <div class="logo">zepto<span>.</span></div>

    <div class="success-icon">✓</div>

    <h2>Order Delivered Successfully!</h2>

    <p class="message">
        ${orderResponse.message}
    </p>

    <h3 class="section-title">Order Details</h3>

    <div class="order-card">

        <div class="order-row">
            <span class="label">Order ID</span>
            <span class="value">${orderResponse.orderID}</span>
        </div>

        <div class="order-row">
            <span class="label">Order Number</span>
            <span class="value">${orderResponse.orderNumber}</span>
        </div>

        <div class="order-row">
            <span class="label">Product Name</span>
            <span class="value">${orderResponse.orderName}</span>
        </div>

        <div class="order-row">
            <span class="label">Order Status</span>
            <span class="status">${orderResponse.orderStatus}</span>
        </div>

        <div class="order-row">
            <span class="label">Payment Status</span>
            <span class="payment">${orderResponse.paymentStatus}</span>
        </div>

    </div>

    <div class="footer">
        Thank you for shopping with Zepto ❤️
    </div>

</div>

</body>
</html>
