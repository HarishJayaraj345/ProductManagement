package com.CrudUsingJPA.ProductManagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CrudUsingJPA.ProductManagement.model.Product;
import com.CrudUsingJPA.ProductManagement.repo.Myrepository;

import jakarta.transaction.Transactional;


@Service
class ProductService implements serviceInterface{

	@Autowired
	private Myrepository repo;


	@Override
	public List<Product> getAllProduct() {
		return repo.findAll();
	}

	@Override
	public Product addProduct(Product product) {
		return repo.save(product);
	}

	@Override
	public Optional<Product> findProduct(int id) {
		return repo.findById(id);
	}

	@Override
	public Product updateproduct(int id,Product newdata) {
		Product product = repo.findById(id).orElseThrow(()-> new RuntimeException("Product not found !"));
		product.setAvailability(newdata.getAvailability());
		product.setPrice(newdata.getPrice());
		return repo.save(product);
	}

	@Override
	public Product patchProduct(int id, Product patchdata) {

		Product product = repo.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found"));

		if (patchdata.getAvailability() != null) {
			product.setAvailability(patchdata.getAvailability());
		}

		if (patchdata.getPrice() != null) {
			product.setPrice(patchdata.getPrice());
		}

		return repo.save(product);
	}

	@Override
	public String deleteProduct(int id) {
		Product product = repo.findById(id)
				.orElseThrow(() -> new RuntimeException("Product not found"));
		repo.delete(product);
		return "Product deleted";
	}

	@Override
	public List<Product> findbyProduct(String category) {
		return repo.findByCategory(category);
	}

	@Override
	public List<Product> findAvailableProduct() {
		
		return repo.findByAvailabilityTrue();
	}

	@Override
	public List<Product> AvailableCategoryProduct(String category) {
		return repo.findByAvailabilityTrueAndCategory(category);
	}

	@Override
	public List<Product> findProductByPrice(int price) {
		return repo.findByPriceGreaterThan(price);
	}

	@Override
	public List<String> showAllProductNames() {
		return repo.showAllProductNames();
	}

	@Override
	public List<Product> findByPriceBetween(int min, int max) {
		return repo.findByPriceBetween(min, max);
	}

	@Override
	public List<Product> findByCategoryOrCategory(String type1, String type2) {
		return repo.findByCategoryOrCategory(type1, type2);
	}

	@Override
	public List<Product> findByAvailabilityAndPriceLessThan(int status, int price) {
		
		return repo.findByAvailabilityAndPriceLessThan(status, price);	
		
	}

	@Override
	public List<Product> findAllByOrderByPriceAsc() {
		return repo.findAllByOrderByPriceAsc();
	}

	@Override
	public long countByCategory(String category) {
		return repo.countByCategory(category);
	}

	@Override
	public List<Product> topFiveRichProducts(){
		return repo.topFiveRichProducts();
	}

	@Override
	public long getProductcountBetweenRange(int min, int max) {
		return repo.getProductcountBetweenRange(min, max);
	}

	@Override
	public List<String> distinctProductName() {
		return repo.distinctProductName();
	}

	
	@Transactional
	@Override
	public int UpdateProductByName(String productName, int newPrice, boolean availability) {
		return repo.updateProductByName(newPrice, availability, productName);
	}

	@Override
	public List<Product> AvtiveProducts(boolean availability) {
		return repo.AvtiveProducts(availability);
	}

	@Override
	public List<String> productNamesbyCategory(String category) {
		return repo.productNamesbyCategory(category);
	}

	
	




}
