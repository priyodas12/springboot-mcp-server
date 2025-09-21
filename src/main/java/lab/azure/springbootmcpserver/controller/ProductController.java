package lab.azure.springbootmcpserver.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import lab.azure.springbootmcpserver.model.Product;
import lab.azure.springbootmcpserver.model.ProductRequest;
import lab.azure.springbootmcpserver.model.ProductResponse;
import lab.azure.springbootmcpserver.service.ProductService;
import lombok.extern.log4j.Log4j2;

@Log4j2
@RestController(value = "/api/v1")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@PostMapping("/products")
	public ResponseEntity<ProductResponse> addProducts(@RequestBody ProductRequest productRequest) {
		log.info("{ addProducts } - add products request {}", productRequest);
		return ResponseEntity.ok(productService.createProducts(productRequest));
	}

	@GetMapping("/products/top-sold")
	public ResponseEntity<List<Product>> getTopSoldProducts() {
		log.info("{ getTopSoldProducts } - get products request");
		return ResponseEntity.ok(productService.getTopSoldProducts());
	}

	@GetMapping("/products/color/{color}")
	public ResponseEntity<List<Product>> getProductByColor(@PathVariable("color") String color) {
		log.info("{ getProductByColor } - get products by color {}", color);
		return ResponseEntity.ok(productService.getColorProducts(color));
	}

	@GetMapping("/products/latest")
	public ResponseEntity<List<Product>> getLatestProducts() {
		log.info("{ getLatestProducts } - get latest products request");
		return ResponseEntity.ok(productService.getNewlyCreatedProducts());
	}

}
