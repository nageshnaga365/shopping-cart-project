package com.company.shoppingcart.controller;

import com.company.shoppingcart.entity.Product;
import com.company.shoppingcart.service.ProductService;
import com.company.shoppingcart.dto.ProductRequestDTO;
import com.company.shoppingcart.dto.ProductResponseDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

	@GetMapping("/{id}")
	public Product getProductById(@PathVariable Long id) {
    		return productService.getProductById(id);
	}
    @PostMapping
public ProductResponseDTO addProduct(
        @RequestBody ProductRequestDTO requestDTO) {

    return productService.addProduct(requestDTO);

}
@PutMapping("/{id}")
public Product updateProduct(@PathVariable Long id,
                             @RequestBody Product product) {

    return productService.updateProduct(id, product);
}
@DeleteMapping("/{id}")
public String deleteProduct(@PathVariable Long id) {

    return productService.deleteProduct(id);

}
}
