package com.nt.dao;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.nt.entity.Product;
import com.nt.mapper.ProductMapper;

@Component
@Repository
public class ProductDao {
@Autowired
private JdbcTemplate jdbcTemplate;
public boolean add(Product p) {
	try {
		Object[] args = { p.getId(), p.getName(), p.getPrice(), p.getQty(), p.getBrand(),p.getBatchno(),p.getExpirydate()};
		int result = jdbcTemplate.update("insert into product values (?,?,?,?,?,?,?)", args);
		if (result == 1)
			return true;
	} catch (Exception e2) {
		e2.printStackTrace();
	}
	return false;
}

public boolean updatedata(int id, String name, int price, int qty, String brand, String batchno, int exp) {


try
{
Object []args= {price,qty,brand,batchno,exp,id};
int result=jdbcTemplate.update("update product set price=?,qty=?,brand=?,batchno=? ,expirydate=? where id=?",args);
if(result==1)
	return true;
}catch(Exception e)
{
e.printStackTrace();

}
return false;
}


public Product selectbyid(int id) {
	Object[] args = { id };
	Product pr = jdbcTemplate.queryForObject("select *from product where id=?", new ProductMapper(), args);
	return pr;
}

public List<Product> allRecords() {
	List<Product> list = jdbcTemplate.query("select * from product", new ProductMapper());
	return list;
	}

	

	

	

	  
	    public List<Product> findByPriceLessThan(int price) {
	    	List<Product> list = jdbcTemplate.query("SELECT * FROM product WHERE price < ?", new Object[]{price}, new ProductMapper());
	        return list;
	       	    }

	   
	    public List<Product> findByBrandIdAndPriceLessThan(int brandId, int price) {
	        String sql = "SELECT * FROM product WHERE brand = ? AND price < ?";
	        return jdbcTemplate.query(sql, new Object[]{brandId, price}, new BeanPropertyRowMapper<>(Product.class));
	    }

	   
	    public List<Product> findByExpiryDateBefore(LocalDate date) {
	        String sql = "SELECT * FROM product WHERE expiry_date < ?";
	        return jdbcTemplate.query(sql, new Object[]{Date.valueOf(date)}, new BeanPropertyRowMapper<>(Product.class));
	    }

	    public boolean deleteById(int id) {
	        String sql = "DELETE FROM product WHERE id = ?";
	        int rows = jdbcTemplate.update(sql, id); // delete झालेल्या rows count
	        return rows > 0; // true जर row delete झाला असेल, else false
	    }

		

		
}
