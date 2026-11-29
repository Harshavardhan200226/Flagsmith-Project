package com.normal.service.product;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.request;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.normal.dto.ImageDTO;
import com.normal.dto.ProductDTO;
import com.normal.model.Category;
import com.normal.model.Image;
import com.normal.model.Product;
import com.normal.repository.CategoryRepository;
import com.normal.repository.ImageRepository;
import com.normal.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	private final ProductRepository productReposiory;
	private final CategoryRepository categoryRepository;
	private final ModelMapper modelMapper;
	private final ImageRepository imageRepository;
	@Override
	public Product addProduct(AddProductRequest request) {
		 // check if the category is found in the DB
        // If Yes, set it as the new product category
        // If No, the save it as a new category
        // The set as the new product category.
		Category category=Optional.ofNullable(category.findByName(request.getCategory().getName()))
							.orElseGet(() -> {
								Category newCategory=new Category(request.getCategory().getName());
								return categoryRepository.save(newCategory);
							});
		request.setCategory(category);
		return ProductRepository.save(createProduct(request, category));
	}
	private Product createProduct(AddProductRequest request, Category category) {
		return new Product( request.getName(), request.getBrand(), request.getPrice(), request.getInventory(), request.getDescription(), category);
	}
	@Override
	public Product getProductById(Long id) {
		return ProductRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
	}
	@Override
	public void deleteProductById(Long id) {
		ProductRepository.findById(id).ifPresentOrElse(ProductRepository :: delete, () -> { throw new ResourceNotFoundException("Product not found");});
	}
	@Override
	public Product updateProduct(ProductUpdateRequest request, Long productId) {
		return productRepository.findById(productId)
				.map(existingProduct -> updateExistingProduct(existingProduct, request))
				.map(ProductRepository :: save)
				.orElseThrow(() -> new ResourceNotFoundException("Product not found"));
	}
	private Product updateExistingProduct(Product existingProduct, ProductUpdateRequest request) {
		existingProduct.setName(request.getName());
		existingProduct.setBrand(request.getBrand());
		existingProduct.setInventory(request.getInventory());
		existingProduct.setDescrition(request.getDescription());
		Category category=categoryRepository.findByName(request.getCategory().getName());
		existingProduct.setCategory(category);
		return existingProduct;
	}
	@Override
	public List<Product> getAllProducts(){
			return ProductRepository.findAll();
	}
	@Override
	public List<Product> getProductByCategory(String category){
		return ProductRepository.findByCategoryName(category);
	}
	@Override
	public List<Product> getProductsByBrand(String brand){
		return ProductRepository.findByBrand(brand);
	}
	@Override
	public List<Product> getProductsByBrandName(String brand, String name){
		return ProductRepository.findByBrandAndName(brand, name);
	}
	@Override
	public Long countProductByBrandAndName(String brand, String name) {
		return ProductRepository.countByBrandAndName(brand, name);
	}
	@Override
	public List<ProductDTO> getConvertedProducts(List<Product> products){
		return products.stream().map(this:: convertToDto).toList();
	}
	@Override
	public ProductDTO convertToDto(Product product) {
		ProductDTO productDTO=modelMapper.map(product, ProductDTO.class);
		List<Image> images=imageRepository.findByProductId(product.getId());
		List<ImageDTO> imageDTOs= images.stream()
				.map(image -> modelMapper.map(image,ImageDTO.class))
				.toList();
		productDTO.setImages(imageDTOs);
		return productDTO;
	}
}
