package com.CrudUsingJPA.ProductManagement.service;

import java.util.List;
import java.util.Optional;
import com.CrudUsingJPA.ProductManagement.model.Product;

public interface serviceInterface {
    
	// get all products
	public List<Product> getAllProduct();
    
	// add products
	public Product addProduct(Product product);
    
	// find product
	public Optional<Product> findProduct(int id);
     
	// update product
	public Product updateproduct(int id, Product newdata);
    
	// patch Product
	public Product patchProduct(int id, Product patchdata);
   
	// delete Product
	public String deleteProduct(int id);
    
	////////////////////////////////////////////////////////
	
	// find category
	public List<Product> findbyProduct(String category);
   
	// find available 
	public List<Product> findAvailableProduct();
    
	// find available category products
	public List<Product> AvailableCategoryProduct(String category);
   
	// find products by price
	public List<Product> findProductByPrice(int price);
    
	// list product names
	public List<String> showAllProductNames();
    
	// list product between ranges
	public List<Product> findByPriceBetween(int min, int max);
     
	// list the two types of productName
	public List<Product> findByCategoryOrCategory(String type1, String type2);
    
	// active product with less price
	public List<Product> findByAvailabilityAndPriceLessThan(int status, int price);
   
	// sort by price
	public List<Product> findAllByOrderByPriceAsc();
    
	// count the category
	public long countByCategory(String category);
    
	
	///////////////////////////////////////////////////////////
	
	// top 5 rich product
	List<Product> topFiveRichProducts();
    
	// productcountbyrange
	public long getProductcountBetweenRange(int min, int max);

	// unique product name
	public List<String> distinctProductName();
    
	// update product by name

	public int UpdateProductByName(String productName, int newPrice, boolean availability);
    
	// active products
	public List<Product> AvtiveProducts(boolean availability);
    
	// get pnames by category
	public List<String> productNamesbyCategory(String category);
	
	
	

	

}
