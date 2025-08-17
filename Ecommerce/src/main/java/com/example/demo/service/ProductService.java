package com.example.demo.service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Product;
import com.example.demo.repo.ProductRepo;

@Service
public class ProductService {
	@Autowired
	private ProductRepo productRepo;

	public List<Product> getAllProducts(){
		return productRepo.findAll();
		
	}

	public Product getProductById(int id) {
		return productRepo.findById(id).orElse(new Product(-1));
	}

	public Product addProduct(Product product, MultipartFile image) throws IOException {
		product.setImageName(image.getOriginalFilename());
		product.setImageType(image.getContentType());
		product.setImageData(image.getBytes());
		return productRepo.save(product);
	}
	//ADD OR UPDATE HAS ONE METHOD ONLY SAVE .
	public Product updateProduct(Product product, MultipartFile image) throws IOException {
		product.setImageName(image.getOriginalFilename());
		product.setImageType(image.getContentType());
		product.setImageData(image.getBytes());
		return productRepo.save(product);
		
	}

	public void deleteProductById(int id) {
		productRepo.deleteById(id);
		// TODO Auto-generated method stub
		
	}

	public List<Product> searchProducts(String keyword) {
		return productRepo.searchProducts(keyword);
	}


}
