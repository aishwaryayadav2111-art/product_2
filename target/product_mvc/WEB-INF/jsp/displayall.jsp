<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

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
					<th>Batchno</th>
				<th>Exp date</th>
										<th>producttype</th>
					

				</tr>
			</thead>
			<tbody>
<c:forEach var="p" items="${plist}">
			
				<tr>
				
					<td>${p.id }</td>
					<td>${p.name }</td>
					<td>${p.price }</td>
					<td>${p.qty }</td>
					<td>${p.brand}</td>
					<td>${p.batchno}</td>
					<td>${p.expirydate }</td>
					<td>${p.producttype }</td>
					
<td>
    <a href="update-form?id=${p.id}" class="btn btn-primary btn-sm">edit</a>
</td>
					
				</tr>
				
				</c:forEach>
			</tbody>
		</table>
		<a href="index.jsp">Back</a>
		
	</div>

</body>
</html>
