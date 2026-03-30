package com.CrudUsingJPA.ProductManagement.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.CrudUsingJPA.ProductManagement.model.Product;
import com.CrudUsingJPA.ProductManagement.service.serviceInterface;

@RestController
public class ProductController {
	
  @Autowired	
  private serviceInterface service;
	
	@GetMapping("/getAllProduct")
	public List<Product> getAllProduct() {
		return service.getAllProduct();
	}
	
	@GetMapping("/findProduct/{id}")
	public Optional<Product> findProduct(@PathVariable int id) {
		return service.findProduct(id);
	}
	
	@PostMapping("/addProduct")
	public Product addProduct(@RequestBody Product product) {
		return service.addProduct(product);
	}
	
	@PutMapping("/updateProduct/{id}")
	public Product updateProduct(@PathVariable int id,@RequestBody Product newdata) {
		return service.updateproduct(id,newdata);
	}

	@PatchMapping("/patchProduct/{id}")
	public Product patchProduct(@PathVariable int id, @RequestBody Product patchdata) {
	    return service.patchProduct(id, patchdata);
	}
	
	@DeleteMapping("/deleteProduct/{id}")
	public String deleteProduct(@PathVariable int id) {
		return service.deleteProduct(id);
	}
	
	///////////////////////////////////////////////////////////////////////////////////
	
	@GetMapping("/findbyCategory")
	public  List<Product> findByCategory(@RequestParam String category){
		return service.findbyProduct(category);
	}
	
	@GetMapping("/findAvailablilityProducts")
	public List<Product> AvailableProduct(){
		return service.findAvailableProduct();
	}
	
	@GetMapping("/AvailableCategoryProduct")
	public List<Product> AvailableCategoryProduct(@RequestParam String category){
		return service.AvailableCategoryProduct(category);
	}
	
	@GetMapping("/findproductsbyprice")
	public List<Product> findProductByPrice(@RequestParam int price){
		return service.findProductByPrice(price);
	}
	
	@GetMapping("/findByPriceBetween")
	public List<Product> findByPriceBetween(@RequestParam int min,@RequestParam int max){
		return service.findByPriceBetween(min,max);
	}
	
	@GetMapping("/findByProductNameContainingOrProductNameContaining")
	public List<Product> findByCategoryOrCategory(@RequestParam String type1 , @RequestParam String type2){
		return service.findByCategoryOrCategory(type1,type2);
	}
	
	@GetMapping("/findbyAvailabilityAndPriceLessthan")
	public List<Product> findbyAvailabilityAndPriceLessthan(@RequestParam int status , @RequestParam int price){
		return service.findByAvailabilityAndPriceLessThan(status,price);
	}
	
	@GetMapping("/findAllByOrderByPriceAsc")
	public List<Product> findAllByOrderByPriceAsc(){
		return service.findAllByOrderByPriceAsc();
	}
	
	@GetMapping("/countByCategory")
	public long countByCategory(@RequestParam String category){
		return service.countByCategory(category);
	}
	/////////////////////////////////////////////////////////////////////////////////////
	
	@GetMapping("/showAllProductNames")
	public List<String> showAllProductNames(){
		return service.showAllProductNames();
	}
	
	/////////////////////////////////////////////////////////////////////////////////////
	
	@GetMapping("/productNamesbyCategory")
	public List<String> productNamesbyCategory(@RequestParam String category){
		return service.productNamesbyCategory(category);
	}
	
	@GetMapping("/TopFiveRichProducts")
	public List<Product> topFiveRichProducts(){
		return service.topFiveRichProducts();
	}
	
	@GetMapping("/getProductcountBetweenRange")
	public long getProductcountBetweenRange(@RequestParam int min,@RequestParam int max) {
		return service.getProductcountBetweenRange(min,max);
	}
	
	@GetMapping("/distinctProductName")
	public 	List<String> distinctProductName(){
		return service.distinctProductName();
	}
	
	@PutMapping("/UpdateProductByName")
	public int UpdateProductByName(@RequestParam String productName ,@RequestParam int newPrice ,@RequestParam boolean availability) {
		return service.UpdateProductByName(productName,newPrice,availability);
	}
	
	@GetMapping("/AvtiveProducts")
	public List<Product> AvtiveProducts(@RequestParam boolean availability){
		return service.AvtiveProducts(availability);
	}
	

}
