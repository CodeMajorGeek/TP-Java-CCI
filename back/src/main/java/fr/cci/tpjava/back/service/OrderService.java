package fr.cci.tpjava.back.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import fr.cci.tpjava.back.exception.WrongOrderStatusException;
import fr.cci.tpjava.back.model.Order;
import fr.cci.tpjava.back.model.OrderStatus;
import fr.cci.tpjava.back.repository.OrderRepository;

@Service
public class OrderService {

	private final OrderRepository orderRepository;

	public OrderService(OrderRepository orderRepository) {
		this.orderRepository = orderRepository;
	}

	/**
	 * Returns all orders as a new list for the REST layer.
	 */
	public List<Order> listAll() {
		return new ArrayList<Order>(orderRepository.findAll());
	}

	/**
	 * Simple lookup by id, using the in-memory repository.
	 */
	public Optional<Order> findById(Long id) {
		return Optional.of(orderRepository.findById(id));
	}

	/**
	 * Applies a new status on an order and checks a small business rule:
	 * I don't allow direct transitions between ACCEPTED and CANCELED.
	 */
	public void changeStatus(Long orderId, OrderStatus newStatus) {
		Order order = orderRepository.findById(orderId);

		final OrderStatus oldStatus = order.getStatus();
		if ((oldStatus.equals(OrderStatus.ACCEPTED) && newStatus.equals(OrderStatus.CANCELED))
				|| (oldStatus.equals(OrderStatus.CANCELED) && newStatus.equals(OrderStatus.ACCEPTED))) {
			throw new WrongOrderStatusException(oldStatus, newStatus);
		}

		order.setStatus(newStatus);
	}
}
