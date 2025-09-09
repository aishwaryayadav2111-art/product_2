package com.nt.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.nt.entity.Product;


	public class ProductMapper implements RowMapper<Product> {
		public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
			int id = rs.getInt("id");
			String name = rs.getString("name");
			int price = rs.getInt("price");
			int qty = rs.getInt("qty");
			String brand = rs.getString("brand");
			String batchno = rs.getString("batchno");
			int expirydate = rs.getInt("expirydate");
String producttype=rs.getString("producttype");
			Product p= new Product(id, name, price,qty,brand,batchno,expirydate,producttype);
			return p;
		}
	}


