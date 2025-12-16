package fr.cci.tpjava.back.model;

public class Product {

	private Long id;
	/** Display name of the product. */
	private String name;
	/** Short description shown in the UI. */
	private String description;
	/** Unit price in euros. */
	private Float unitPrice;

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

	public Float getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Float unitPrice) {
		this.unitPrice = unitPrice;
	}
}
