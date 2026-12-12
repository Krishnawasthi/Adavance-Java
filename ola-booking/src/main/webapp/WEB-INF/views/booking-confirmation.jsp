<meta charset="UTF-8">```jsp
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ola Ride Confirmation</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f5f7;
            margin: 0;
            padding: 0;
        }

        .container {
            width: 420px;
            margin: 80px auto;
            background: white;
            padding: 35px;
            border-radius: 12px;
            box-shadow: 0 5px 20px rgba(0, 0, 0, 0.1);
            text-align: center;
        }

        .success-icon {
            width: 70px;
            height: 70px;
            line-height: 70px;
            margin: 0 auto 20px;
            background: #dcfce7;
            color: #16a34a;
            border-radius: 50%;
            font-size: 38px;
            font-weight: bold;
        }

        h2 {
            color: #15803d;
            margin-bottom: 10px;
        }

        .subtitle {
            color: #777;
            margin-bottom: 30px;
        }

        .details {
            background: #f8fafc;
            padding: 20px;
            border-radius: 8px;
            text-align: left;
        }

        .detail-row {
            padding: 12px 0;
            border-bottom: 1px solid #e5e7eb;
        }

        .detail-row:last-child {
            border-bottom: none;
        }

        .label {
            color: #666;
            font-size: 14px;
        }

        .value {
            float: right;
            color: #222;
            font-weight: bold;
        }

        .status {
            color: #16a34a;
            text-transform: capitalize;
        }

        .footer {
            margin-top: 25px;
            color: #888;
            font-size: 13px;
        }

        .home-btn {
            display: inline-block;
            margin-top: 20px;
            padding: 12px 25px;
            background: #16a34a;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .home-btn:hover {
            background: #15803d;
        }
    </style>
</head>

<body>

    <div class="container">

        <div class="success-icon">&#10003;</div>

        <h2>Ride Booked Successfully!</h2>

        <p class="subtitle">
            Your Ola ride has been confirmed.
        </p>

        <div class="details">

            <div class="detail-row">
                <span class="label">Customer Name</span>
                <span class="value">${bookingResponse.customerName}</span>
            </div>

            <div class="detail-row">
                <span class="label">Booking ID</span>
                <span class="value">${bookingResponse.bookingId}</span>
            </div>

            <div class="detail-row">
                <span class="label">Booking Status</span>
                <span class="value status">${bookingResponse.bookingStatus}</span>
            </div>

        </div>

        <a href="${pageContext.request.contextPath}/" class="home-btn">
            Book Another Ride
        </a>

        <p class="footer">
            Thank you for choosing Ola!
        </p>

    </div>

</body>
</html>
```
<title>booking confirmation</title>
</head>
<body>
${bookingResponse.customerName } <br>
${bookingResponse.bookingId} <br>
${bookingResponse.bookingStatus } <br>
</body>
</html>