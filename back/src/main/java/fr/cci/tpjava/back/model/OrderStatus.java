package fr.cci.tpjava.back.model;

/**
 * Simple lifecycle for an order: work in progress, accepted or canceled.
 */
public enum OrderStatus {
	WIP("En cours"), ACCEPTED("Validée"), CANCELED("Annulée");

	private String name;

	private OrderStatus(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return name;
	}
}