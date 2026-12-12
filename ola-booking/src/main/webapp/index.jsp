```jsp
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ola Ride Booking</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f2f5f7;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 400px;
            margin: 60px auto;
            padding: 30px;
            background-color: white;
            border-radius: 10px;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
        }

        h2 {
            text-align: center;
            color: #222;
            margin-bottom: 25px;
        }

        label {
            display: block;
            margin-bottom: 7px;
            font-weight: bold;
            color: #444;
        }

        input[type="text"] {
            width: 100%;
            padding: 10px;
            margin-bottom: 18px;
            border: 1px solid #ccc;
            border-radius: 5px;
            box-sizing: border-box;
        }

        input[type="submit"] {
            width: 100%;
            padding: 12px;
            background-color: #16a34a;
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 16px;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background-color: #15803d;
        }
    </style>
</head>

<body>

    <div class="container">

        <h2>Ola Ride Booking</h2>

        <form action="${pageContext.request.contextPath}/booking/book"
              method="post">

            <label>Customer Name</label>
            <input type="text" name="customerName" required />

            <label>Mobile Number</label>
            <input type="text" name="mobileNumber" required />

            <label>Pickup Location</label>
            <input type="text" name="pickupLocation" required />

            <label>Drop Location</label>
            <input type="text" name="dropLocation" required />

            <label>Ride Type</label>
            <input type="text" name="rideType" required />

            <input type="submit" value="Book Ride" />

        </form>

    </div>

</body>
</html>