package com.company.shoppingcart.service;

import com.company.shoppingcart.entity.Product;
import com.company.shoppingcart.repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.company.shoppingcart.dto.ProductRequestDTO;
import com.company.shoppingcart.dto.ProductResponseDTO;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public ProductResponseDTO addProduct(ProductRequestDTO requestDTO) {

    Product product = new Product();

    product.setName(requestDTO.getName());
    product.setDescription(requestDTO.getDescription());
    product.setPrice(requestDTO.getPrice());
    product.setQuantity(requestDTO.getQuantity());

    Product savedProduct = productRepository.save(product);

    return new ProductResponseDTO(
            savedProduct.getId(),
            savedProduct.getName(),
            savedProduct.getDescription(),
            savedProduct.getPrice(),
            savedProduct.getQuantity()
    );
}
	public Product getProductById(Long id) {
    		return productRepository.findById(id).orElse(null);
	}
public Product updateProduct(Long id, Product product) {

    Product existingProduct = productRepository.findById(id).orElse(null);

    if (existingProduct != null) {

        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());

        return productRepository.save(existingProduct);
    }

    return null;
}
public String deleteProduct(Long id) {

    Product existingProduct = productRepository.findById(id).orElse(null);

    if (existingProduct != null) {

        productRepository.delete(existingProduct);

        return "Product deleted successfully";
    }

    return "Product not found";
}
}
