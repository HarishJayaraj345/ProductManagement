package com.CrudUsingJPA.ProductManagement.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

@NamedQueries({   //JPQL
    @NamedQuery(
        name = "Product.showAllProductNames",
        query = "SELECT product.productName FROM Product product",
        resultClass =  String.class
    )
})

@NamedNativeQueries({   // native query
	
	@NamedNativeQuery(
		    name = "Product.topFiveRichProducts",
		    query = "SELECT * FROM product ORDER BY price DESC LIMIT 5",
		    resultClass = Product.class
		)
})



@Entity
public class Product {
	
	@Id
	private Integer id;
	@Column(name = "productname")
	private String productName;
	private String category;
	private Integer price;
	private Boolean availability;
	
	public Product() {}

	public Product(Integer id, String productName, String category, Integer price, Boolean availability) {
		this.id = id;
		this.productName = productName;
		this.category = category;
		this.price = price;
		this.availability = availability;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Integer getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	public Boolean getAvailability() {
		return availability;
	}

	public void setAvailability(Boolean availability) {
		this.availability = availability;
	}

	@Override
	public String toString() {
		return "Product [id=" + id + ", productName=" + productName + ", category=" + category + ", price=" + price
				+ ", availability=" + availability + "]";
	};
	
		
	

}
