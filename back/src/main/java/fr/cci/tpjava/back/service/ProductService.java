package fr.cci.tpjava.back.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.cci.tpjava.back.model.Product;
import fr.cci.tpjava.back.repository.ProductRepository;

@Service
public class ProductService {

	private ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	/**
	 * Returns all products as a new list so callers can't change the repository data.
	 */
	public List<Product> listAll() {
		return new ArrayList<Product>(productRepository.findAll());
	}

	/**
	 * Finds one product by id, wrapped in an Optional.
	 */
	public Optional<Product> findById(Long id) {
		return Optional.of(productRepository.findById(id));
	}
}
