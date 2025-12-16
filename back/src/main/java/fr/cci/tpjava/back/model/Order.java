package fr.cci.tpjava.back.model;

import java.util.List;

public class Order {

	/** Technical id of the order. */
	private Long id;
	/** List of products included in the order. */
	private List<Product> products;
	/** Total amount of the order. */
	private Float total;
	/** Current status (WIP, ACCEPTED, CANCELED). */
	private OrderStatus status;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	public Float getTotal() {
		return total;
	}

	public void setTotal(Float total) {
		this.total = total;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}
}
