<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Delete Result</title>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
</head>
<body>

<div class="container">
    <h2>Delete Result</h2>

   <h3 style="color: green">${msg}</h3>
<h3 style="color: red">${errorMsg}</h3>

   
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>Product Id</th>
                    <th>Product Name</th>
                    <th>Price</th>
                    <th>Quantity</th>
                    <th>Brand</th>
                    <th>Batchno</th>
                    <th>Exp date</th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td>${p.id}</td>
                    <td>${p.name}</td>
                    <td>${p.price}</td>
                    <td>${p.qty}</td>
                    <td>${p.brand}</td>
                    <td>${p.batchno}</td>
                    <td>${p.expirydate}</td>
                </tr>
            </tbody>
        </table>
   

    
  </div>

</body>
</html>
