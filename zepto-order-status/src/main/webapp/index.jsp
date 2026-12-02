
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Zepto - Order Tracking</title>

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
}

.container {
    background: white;
    width: 400px;
    padding: 40px 30px;
    border-radius: 18px;
    text-align: center;
    box-shadow: 0 8px 30px rgba(70, 30, 120, 0.15);
}

.logo {
    font-size: 38px;
    font-weight: bold;
    color: #6c2bd9;
    margin-bottom: 10px;
}

.logo span {
    color: #ff4081;
}

h2 {
    color: #333;
    margin-bottom: 10px;
}

.description {
    color: #777;
    font-size: 14px;
    margin-bottom: 30px;
}

label {
    display: block;
    text-align: left;
    color: #444;
    font-weight: bold;
    margin-bottom: 10px;
}

input[type="text"] {
    width: 100%;
    padding: 14px;
    border: 1px solid #ddd;
    border-radius: 8px;
    outline: none;
    font-size: 15px;
    margin-bottom: 20px;
}

input[type="text"]:focus {
    border-color: #6c2bd9;
    box-shadow: 0 0 5px rgba(108, 43, 217, 0.2);
}

button {
    width: 100%;
    padding: 14px;
    background: #6c2bd9;
    color: white;
    border: none;
    border-radius: 8px;
    font-size: 16px;
    font-weight: bold;
    cursor: pointer;
    transition: 0.3s;
}

button:hover {
    background: #5019b5;
    transform: translateY(-2px);
}

.footer {
    margin-top: 25px;
    color: #999;
    font-size: 12px;
}

</style>
</head>

<body>

<div class="container">

    <div class="logo">zepto<span>.</span></div>

    <h2>Track Your Order</h2>

    <p class="description">
        Your groceries are just around the corner!
    </p>

    <form action="orderStatus" method="get">

        <label>Enter Your Order ID</label>

        <input type="text"
               name="orderID"
               placeholder="Enter your order ID"
               required>

        <button type="submit">
            Check Order Status →
        </button>

    </form>

    <div class="footer">
        Delivered with love by Zepto ❤️
    </div>

</div>

</body>
</html>
