package fr.cci.tpjava.back.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import fr.cci.tpjava.back.model.Product;

@Repository
public class ProductRepository {

	private static final Map<Long, Product> PRODUCTS = new HashMap<>();

	static {
		// For this exercise I keep products in memory instead of using a database.
		Product p1 = new Product();
		p1.setId(0L);
		p1.setName("Café");
		p1.setDescription("Café moulu 250g");
		p1.setUnitPrice(4.50f);

		Product p2 = new Product();
		p2.setId(1L);
		p2.setName("Thé vert");
		p2.setDescription("Thé vert en sachets x20");
		p2.setUnitPrice(3.20f);

		Product p3 = new Product();
		p3.setId(2L);
		p3.setName("Chocolat noir");
		p3.setDescription("Tablette 70% cacao 100g");
		p3.setUnitPrice(2.80f);

		PRODUCTS.put(p1.getId(), p1);
		PRODUCTS.put(p2.getId(), p2);
		PRODUCTS.put(p3.getId(), p3);
	}

	public Collection<Product> findAll() {
		return PRODUCTS.values();
	}

	public Product findById(Long id) {
		return PRODUCTS.get(id);
	}
}
