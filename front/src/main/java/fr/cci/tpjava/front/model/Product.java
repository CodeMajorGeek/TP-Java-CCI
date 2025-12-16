package fr.cci.tpjava.front.model;

public class Product {

	/** Id coming from the backend. */
	private Long id;
	/** Display name of the product. */
	private String name;
	/** Short description shown in the UI. */
	private String description;
	/** Unit price in euros, aligned with backend field name. */
	private Double unitPrice;

	public Product() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public Double getPrice() {
		return unitPrice;
	}

	public void setPrice(Double price) {
		this.unitPrice = price;
	}
}
