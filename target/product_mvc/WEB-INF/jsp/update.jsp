<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="update-Product" method="post">

		<input type="text" name="id" placeholder="enter id"><br>

		<input type="text" name="name" placeholder="enter name"><br>

		<input type="text" name="price" placeholder="enter price"><br>

		<input type="text" name="qty" placeholder="enter qantity"><br>


		<input type="text" name="brand" placeholder="enter brand"><br>

		<input type="text" name="batchno" placeholder="enter batchno"><br>
		
		<input type="text" name="expirydate" placeholder="enter expiry"><br>

<input type="text" name="producttype" placeholder="enter product type">

		<input type="submit" value="update">
	</form>
</body>
</html>