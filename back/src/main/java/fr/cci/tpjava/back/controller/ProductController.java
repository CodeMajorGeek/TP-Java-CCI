package fr.cci.tpjava.back.controller;

import fr.cci.tpjava.back.model.Product;
import fr.cci.tpjava.back.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/produits")
public class ProductController {

	private final ProductService produitService;

	public ProductController(ProductService produitService) {
		this.produitService = produitService;
	}

	/**
	 * GET /produits - returns all products for the frontend.
	 */
	@GetMapping
	public ResponseEntity<List<Product>> listProducts() {
		List<Product> produits = produitService.listAll();
		return ResponseEntity.ok(produits);
	}

	/**
	 * GET /produits/{id} - returns one product or 404.
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Product> getProductById(@PathVariable("id") Long id) {
		return produitService.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}
}
