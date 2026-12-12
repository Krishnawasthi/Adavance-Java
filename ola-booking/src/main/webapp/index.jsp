<html>
<body>
	<h2>Hello World!</h2>

	<form action="${pageContext.request.contextPath}/booking/book" method="post">

		Customer Name: <input type="text" name="customerName" /> <br>
		<br> Mobile Number: <input type="text" name="mobileNumber" /> <br>
		<br> Pickup Location: <input type="text" name="pickupLocation" />
		<br>
		<br> Drop Location: <input type="text" name="dropLocation" /> <br>
		<br> Ride Type: <input type="text" name="rideType" /> <br>
		<br> <input type="submit" value="Book Ride" />
		
	</form>
</body>
</html>
