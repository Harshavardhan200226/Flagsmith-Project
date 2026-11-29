package com.normal.service.product;

import java.util.List;

import com.normal.dto.ProductDTO;
import com.normal.model.Product;

public interface IProductService {
	Product addProduct(AddProductRequest product);
	Product getProductById(Long id);
	void deleteProductById(Long id);
	Product updateProduct(ProductUpdateRequest product, Long productId);
	List<Product> getAllProducts();
	List<Product> getProductsByCategory(String category);
	List<Product> getProductByBrand(String brand);
	List<Product> getProductByCategoryAndBrand(String category, String brand);
	List<Product> getProductByName(String name);
	List<Product> getProductByBrandAndName(String brand, String name);
	Long countProductsByBrandAndName(String brand, String name);
	List<ProductDTO> getConveredProducts(List<Product> products);
	ProductDTO convertToDto(Product product);
	

}
