package com.CrudUsingJPA.ProductManagement.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.CrudUsingJPA.ProductManagement.model.Product;


@Repository
public interface Myrepository extends JpaRepository<Product, Integer> {
	
	//----------------DerviedMethod----------------------------

	 // find Product by category
	List<Product> findByCategory(String Category);
	
	// find available Products
    List<Product>findByAvailabilityTrue();
    
    //find Available category products
    List<Product> findByAvailabilityTrueAndCategory(String category);
    
    // find products greater then 50,000 price
    List<Product> findByPriceGreaterThan(int price);
    
    // find Products Range between
    List<Product> findByPriceBetween(int min,int max );
    
    //Search by nameIn ,findByCategoryIn(...)
    List<Product> findByCategoryOrCategory(String name1,String name2);
    
    // active product with filter price
    List<Product> findByAvailabilityAndPriceLessThan(int status,int price);
    
    // Sort by price  , findTop1ByOrderByPriceAsc
    List<Product> findAllByOrderByPriceAsc();
    
    // count the category
    long countByCategory(String category);
    
   // -------------------JPQL---------------------------
    
    // fetchAllProductNames QN
    List<String> showAllProductNames();
    
    // -----------------native--------------------------
    
    @Query(value="Select productname from product where category =?1 ", nativeQuery = true )
    List<String> productNamesbyCategory(String category);
    

	List<Product> topFiveRichProducts();
    
	@Query(value = "SELECT COUNT(*) FROM product WHERE price BETWEEN ?1 AND ?2", nativeQuery = true)
	long getProductcountBetweenRange( int min,  int max);
	
	@Query(value= "select distinct productName from product" , nativeQuery = true)
	List<String> distinctProductName();
    
	@Modifying
	@Query(value = "UPDATE product SET price = ?1, availability = ?2 WHERE productname = ?3", nativeQuery = true)
	int updateProductByName(int newprice, boolean availability, String productName);
	
	@Query(value="select * from product where availability = ?1 ", nativeQuery = true )
	List<Product> AvtiveProducts(boolean availability);


    
   
}
