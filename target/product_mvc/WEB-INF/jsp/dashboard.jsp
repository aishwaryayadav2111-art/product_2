<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Dashboard</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f6f9;
        margin: 0;
        padding: 0;
    }
    .container {
        width: 80%;
        margin: auto;
        padding: 20px;
        text-align: center;
    }
    h1 {
        color: #333;
    }
    .menu {
        display: grid;
        grid-template-columns: repeat(3, 1fr);
        gap: 15px;
        margin-top: 30px;
    }
    .menu a {
        display: block;
        padding: 15px;
        text-decoration: none;
        background-color: #007bff;
        color: white;
        border-radius: 8px;
        font-weight: bold;
        transition: 0.3s;
    }
    .menu a:hover {
        background-color: #0056b3;
    }
</style>
</head>
<body>
    <div class="container">
        <h1>Product Dashboard</h1>
        <div class="menu">
<a href="registeration-form">register here</a> 
<a href="update-form">update here</a>
<a href="delete-form">delete selected id</a> 
<a href="select-form">Get record by ID</a> 
<a href="selectAll">All Records</a>
<a href="priceform">get price less than</a>
<a href="brandform">get by brand and price</a>
<a href="getexpired">get expired product</a>    
</div>
    </div>
</body>
</html>
