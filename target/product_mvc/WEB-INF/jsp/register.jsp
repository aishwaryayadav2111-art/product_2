<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="addProduct"method="post">

		<input type="number" name="id" placeholder="enter id"><br>

		<input type="text" name="name" placeholder="enter name"><br>

		<input type="number" name="price" placeholder="enter price"><br>

		<input type="number" name="qty" placeholder="enter qantity"><br>


		<input type="text" name="brand" placeholder="enter brand"><br>

		<input type="text" name="batchno" placeholder="enter batchno"><br>
		<input type="text" name="expirydate" placeholder="enter expiry"><br>
<input type="text" name="producttype" placeholder="enter product type">

		<input type="submit" value="register">
	</form>