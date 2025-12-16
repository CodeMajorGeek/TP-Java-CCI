package fr.cci.tpjava.front.model;

import java.util.List;

public class Order {

	/** Technical id of the order, same as backend. */
	private Long id;
	/** Products belonging to this order. */
	private List<Product> products;
	/** Total amount of the order. */
	private Double total;
	/** Current status of the order. */
	private OrderStatus status;

	public Order() {
	}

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

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}
}
