package fr.cci.tpjava.front.model;

/**
 * Same lifecycle as on the backend: WIP, ACCEPTED, CANCELED.
 */
public enum OrderStatus {
	WIP("En cours"), ACCEPTED("Validée"), CANCELED("Annulée");

	private String name;

	OrderStatus(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return name;
	}
}
