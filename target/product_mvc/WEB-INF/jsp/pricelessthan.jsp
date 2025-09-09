<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
<title>Bootstrap Example</title>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script
	src="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js"></script>
</head>
<body>

	<div class="container">
		<table class="table table-striped">
			<thead>
				<tr>
					<th>product id</th>
					<th>product name</th>
					<th>price</th>
					<th>Quantity</th>
					<th>Brand</th>
					<th>Batch no</th>
				<th>Exp date</th>
					

				</tr>
			</thead>
			<tbody>
		<c:forEach items="${prolist }" var="p">
			
				<tr>
				
					<td>${p.id }</td>
					<td>${p.name }</td>
					<td>${p.price }</td>
					<td>${p.qty }</td>
					<td>${p.brand}</td>
					<td>${p.batchno}</td>
					<td>${p.expirydate }</td>
					
				</tr>
				
				</c:forEach>
			</tbody>
		</table>
	</div>

</body>
</html>
