package fr.cci.tpjava.back.repository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import fr.cci.tpjava.back.model.Order;
import fr.cci.tpjava.back.model.OrderStatus;
import fr.cci.tpjava.back.model.Product;

@Repository
public class OrderRepository {

	private final Map<Long, Order> orders = new HashMap<>();

	public OrderRepository(ProductRepository productRepository) {
		// Build a few sample orders based on the in-memory products.
		Product cafe = productRepository.findById(0L);
		Product the = productRepository.findById(1L);
		Product chocolat = productRepository.findById(2L);

		// Order 0: 1 coffee + 1 chocolate, WIP
		Order order0 = new Order();
		order0.setId(0L);
		List<Product> products0 = new ArrayList<>();
		products0.add(cafe);
		products0.add(chocolat);
		order0.setProducts(products0);
		order0.setTotal(4.50f + 2.80f);
		order0.setStatus(OrderStatus.WIP);

		// Order 1: 2 teas, ACCEPTED
		Order order1 = new Order();
		order1.setId(1L);
		List<Product> products1 = new ArrayList<>();
		products1.add(the);
		products1.add(the);
		order1.setProducts(products1);
		order1.setTotal(3.20f * 2);
		order1.setStatus(OrderStatus.ACCEPTED);

		// Order 2: 1 coffee, CANCELED
		Order order2 = new Order();
		order2.setId(2L);
		List<Product> products2 = new ArrayList<>();
		products2.add(cafe);
		order2.setProducts(products2);
		order2.setTotal(4.50f);
		order2.setStatus(OrderStatus.CANCELED);

		orders.put(order0.getId(), order0);
		orders.put(order1.getId(), order1);
		orders.put(order2.getId(), order2);
	}

	public Collection<Order> findAll() {
		return orders.values();
	}

	public Order findById(Long id) {
		return orders.get(id);
	}
}
