package com.normal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.normal.dto.ProductDTO;
import com.normal.exceptions.ResourceNotFoundException;
import com.normal.model.Product;
import com.normal.request.AddProductRequest;
import com.normal.request.ProductUpdateRequest;
import com.normal.response.ApiResponse;
import com.normal.service.product.IProductService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/products")
public class ProductController {
	private final IProductService productService;
	@GetMapping("/all")
	public ResponseEntity<ApiResponse> getAllProducts(){
		List<Product> products=productService.getAllProducts();
		List<ProductDTO>convertedProducts=productService.getConveredProducts(products);
		return ResponseEntity.ok(new ApiResponse("success",convertedProducts));
	}
	@GetMapping("product/{productId}/product")
	public ResponseEntity<ApiResponse> getProductById(@PathVariable Long productId){
		try {
			Product product=productService.getProductById(productId);
			ProductDTO productDTO=productService.convertToDto(product);
			return ResponseEntity.ok(new ApiResponse("Success",productDTO));
		}catch(ResourceNotFoundException e) {
			return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
		}
	}
	@PostMapping("/add")
	public ResponseEntity<ApiResponse> addProduct(@RequestBody AddProductRequest product){
		try {
			Product theProduct=productService.addProduct(product);
			ProductDTO productDTO=productService.convertToDto(theProduct);
			return ResponseEntity.ok(new ApiResponse("Add product success!",productDTO));
			
		}catch(Exception e) {
			return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse(e.getMessage()));
		}
	}
	@PutMapping("/product/{productId}/update")
	public ResponseEntity<ApiResponse> updateProduct(@RequestBody ProductUpdateRequest request, @PathVariable Long productId){
		try {
			Product theProduct= productService.updateProduct(request, productId);
			ProductDTO productDTO=productService.convertToDto(theProduct);
			return ResponseEntity.ok(new APIResponse("Update product success!",productDTO));
			
		}catch(ResourceNotFoundException e) {
			return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
		}
	}
	@DeleteMapping("/product/{productId}/delete")
	public ResponseEntity<ApiResponse> deleteProduct(@PathVariable Long productId){
		try {
			productService.deleteProductById(productId);
			return ResponseEntity.ok(new ApiResponse("Delete product success!", productId));
		}catch(ResourceNotFoundException e) {
			return ResponseEntity.status(NOT_FOUND).body(new ApiResponse(e.getMessage(),null));
		}
	}
	@GetMapping("/product/by/brand-and-name")
	public ResponseEntity<ApiResponse> getProductByBrandAndName(@RequestParam String brandName, @RequestParam String productName){
		try {
			List<Product> products=productService.getProductByBrandAndName(brandName, productName);
			if(products.isEmpty()) {
				return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products found",null));
			}
			List<ProductDTO> convertedProducts=productService.getConvertedProducts(products);
			return ResponseEntity.ok(new ApiResponse("Success", convertedProducts));
		}catch(Exception e) {
			return ResponseEntity.status(INTERNAL_SERVER_ERROR).getBody()(new ApiResponse(e.getMessage(),null));
		}
	}
	@GetMapping("/products/by/category-and-brand")
	public ResponseEntity<ApiResponse> getProductByCategoryAndBrand(@RequestParam String category, @RequestParam String brand){
		try {
			List<Product> products=productService.getProductByCategoryAndBrand(category, brand);
			if(products.isEmpty()) {
				return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products found",null));
			}
			List<ProductDTO>convertedProducts=productService.getConvertedProducts(products);
			return ResponseEntity.ok(new ApiResponse("success",convertedProducts));
		}catch(Exception e) {
			return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("error",e.getMessage()));
		}
	}
	@GetMapping("/products/{name}/products")
	public ResponseEntity<ApiResponse>getProductByName(@PathVariable String name){
		try {
			List<Product> products=productService.getProductsByName(name);
			if(products.isEmpty()) {
				return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products found",null));
			}
			List<ProductDTO> convertedProducts=productService.getConvertedProducts(products);
			return ResponseEntity.ok(new ApiResponse("success",convertedProducts));
		}catch(Exception e) {
			return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(new ApiResponse("error",e.getMessage()));
		}
	}
	@GetMapping("/product/{category}/all/products")
	public ResponseEntity<ApiResponse> findProductByCategory(@PathVariable String category){
		try {
			List<Product> products=productService.getProductsByCategory(category);
			if(products.isEmpty()) {
				return ResponseEntity.status(NOT_FOUND).body(new ApiResponse("No products found",null));
			}
			List<ProductDTO> convertedProducts=productService.getConvertedProducts(products);
			return ResponseEntity.ok(new ApiResponse("success",convertedProducts));
		}catch(Exception e) {
			return ResponseEntity.ok(new ApiResponse(e.getMessage(),null));
		}
	}
	@GetMapping("/product/count/by-brand/and-name")
	public ResponseEntity<ApiResponse> countProductsByBrandAndName(@RequestParam String brand, @RequestParam String name){
		try {
			Product productCount=productService.countProductsByBrandAndName(brand, name);
			return ResponseEntity.ok(new ApiResponse("Product count!",productCount));
		}catch(Exception e) {
			return ResponseEntity.ok(new ApiResponse(e.getMessage(),null));
		}
	}
	

}
