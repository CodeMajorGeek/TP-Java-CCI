package fr.cci.tpjava.back.exception;

import fr.cci.tpjava.back.model.OrderStatus;

public class WrongOrderStatusException extends IllegalStateException {

	private static final long serialVersionUID = 1L;

	/**
	 * Thrown when I try to change an order status to a forbidden transition.
	 */
	public WrongOrderStatusException(OrderStatus oldStatus, OrderStatus newStatus) {
		super("Le status de la commande ne peut passer de %s à %s !".formatted(oldStatus.toString(),
				newStatus.toString()));
	}
}
