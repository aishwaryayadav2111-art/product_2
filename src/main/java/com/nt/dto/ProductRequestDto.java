package com.nt.dto;

public class ProductRequestDto {
	private int id;
	private String name;
	private int price;
	private int qty;
	private String brand;
	private String batchno;
	private int expirydate;
	private String producttype;

	public ProductRequestDto() {
	
	}
	public ProductRequestDto(int id, String name, int price, int qty, String brand, String batchno, int expirydate,String producttype) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.qty = qty;
		this.brand = brand;
		this.batchno = batchno;
		this.expirydate = expirydate;
        this.producttype=producttype;
	}
	public int getId() {
		return id;
	}
	public String getProducttype() {
		return producttype;
	}
	public void setProducttype(String producttype) {
		this.producttype = producttype;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public String getBatchno() {
		return batchno;
	}
	public void setBatchno(String batchno) {
		this.batchno = batchno;
	}
	public int getExpirydate() {
		return expirydate;
	}
	public void setExpirydate(int expirydate) {
		this.expirydate = expirydate;
	}
	
}


