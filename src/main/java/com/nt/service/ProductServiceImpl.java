package com.nt.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.nt.dao.ProductDao;
import com.nt.dto.ProductRequestDto;
import com.nt.dto.ProductResponseDto;
@Service
@Component
public class ProductServiceImpl {
	@Autowired
	private ProductDao dao;
	public boolean register(ProductRequestDto e) {
		// api calling logic

				RestTemplate template = new RestTemplate();
	           String url="http://localhost:8088/products";
	//header+data
				HttpHeaders headers = new HttpHeaders();
				headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				headers.setContentType(MediaType.APPLICATION_JSON);

				HttpEntity<ProductRequestDto> entity = new HttpEntity<>(e, headers);
				ResponseEntity<String> temp=template.postForEntity(url, entity, String.class);
				String res=temp.getBody();
				if(res.equals("added"))
					return true;
				return false;
	}


public ProductResponseDto getById(int id) {
	RestTemplate template=new RestTemplate();
	final String url="http://localhost:8088/products/id/"+id;

	HttpHeaders headers=new HttpHeaders();
	headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));

	HttpEntity<String> entity=new HttpEntity<>("body",headers);
	ResponseEntity<ProductResponseDto> temp=template.exchange(url,HttpMethod.GET,entity,ProductResponseDto.class);
	System.out.println("API Response Status: " + temp.getStatusCode());
    System.out.println("API Response Body: " + temp.getBody());
	return temp.getBody();
}
public boolean update(ProductRequestDto dto)
{
	RestTemplate template=new RestTemplate();
	String url="http://localhost:8088/products";
	HttpHeaders headers=new HttpHeaders();
	headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
    headers.setContentType(MediaType.APPLICATION_JSON);

	HttpEntity<ProductRequestDto> entity=new HttpEntity<>(dto,headers);
	ResponseEntity<String> temp=template.exchange(url,HttpMethod.PUT,entity,String.class);
	String res=temp.getBody();
	if(res.equals("updated"))
		return true;
	return false;
			}

public List<ProductResponseDto> getAllRecords() {
	RestTemplate template = new RestTemplate();
	String url = "http://localhost:8088/products";
	HttpHeaders headers = new HttpHeaders();
	HttpEntity<String> entity = new HttpEntity<String>("body", headers);
	ParameterizedTypeReference<List<ProductResponseDto>> responseType = new ParameterizedTypeReference<List<ProductResponseDto>>() {
	};
	ResponseEntity<List<ProductResponseDto>> temp = template.exchange(url, HttpMethod.GET, entity, responseType);
	return temp.getBody();
}

public List<ProductResponseDto> getpricelessthan(int price) {

    RestTemplate template = new RestTemplate();
    String url = "http://localhost:8088/products/pricelessthan/" + price;

    HttpHeaders headers = new HttpHeaders();
    headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));

    HttpEntity<String> entity = new HttpEntity<>(headers);
    ParameterizedTypeReference<List<ProductResponseDto>> responseType =
            new ParameterizedTypeReference<List<ProductResponseDto>>() {};
    ResponseEntity<List<ProductResponseDto>> temp =
            template.exchange(url, HttpMethod.GET, entity, responseType);

    return temp.getBody();
}

public List<ProductResponseDto> getexpiredproduct() {
	RestTemplate template = new RestTemplate();
    String url = "http://localhost:8088/products/expired" ;

    HttpHeaders headers = new HttpHeaders();
    headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));

    HttpEntity<String> entity = new HttpEntity<>( headers);
    ParameterizedTypeReference<List<ProductResponseDto>> responseType =
            new ParameterizedTypeReference<List<ProductResponseDto>>() {};
    ResponseEntity<List<ProductResponseDto>> temp =
            template.exchange(url, HttpMethod.GET, entity, responseType);

    return temp.getBody();
}

public List<ProductResponseDto> getbybrandandprice(String brand,int price) {
	RestTemplate template = new RestTemplate();
	String url = "http://localhost:8088/products/brand/" + brand + "/price/" + price;
    		

    HttpHeaders headers = new HttpHeaders();
    headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));

    HttpEntity<String> entity = new HttpEntity<>( headers);
    ParameterizedTypeReference<List<ProductResponseDto>> responseType =
            new ParameterizedTypeReference<List<ProductResponseDto>>() {};
    ResponseEntity<List<ProductResponseDto>> temp =
            template.exchange(url, HttpMethod.GET, entity, responseType);

    return temp.getBody();
}

public String deleteById(int id) {
    boolean deleted = dao.deleteById(id);
    if (deleted) {
        return "Product deleted successfully!";
    } else {
        return "Product not found!";
    }
}
}








