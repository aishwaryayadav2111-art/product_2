package com.nt.service;

import java.util.List;

import com.nt.dto.ProductRequestDto;
import com.nt.dto.ProductResponseDto;

public interface ProductService {
	public boolean register(ProductRequestDto e);
	public ProductResponseDto getById(int id);
	public boolean update(ProductRequestDto dto);
	public List<ProductResponseDto> getAllRecords();
	public List<ProductResponseDto> getpricelessthan(int price);
	public List<ProductResponseDto> getexpiredproduct();
	public List<ProductResponseDto> getbybrandandprice(String brand,int price);
	public String deleteById(int id);


}
