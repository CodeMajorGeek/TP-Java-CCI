package fr.cci.tpjava.back.controller;

import fr.cci.tpjava.back.model.Order;
import fr.cci.tpjava.back.model.OrderStatus;
import fr.cci.tpjava.back.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/commandes")
public class OrderController {

	private final OrderService commandeService;

	public OrderController(OrderService commandeService) {
		this.commandeService = commandeService;
	}

	/**
	 * GET /commandes - returns all orders.
	 */
	@GetMapping
	public ResponseEntity<List<Order>> listerCommandes() {
		List<Order> commandes = commandeService.listAll();
		return ResponseEntity.ok(commandes);
	}

	/**
	 * GET /commandes/{id} - returns one order or 404.
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Order> obtenirCommandeParId(@PathVariable("id") Long id) {
		return commandeService.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	/**
	 * PUT /commandes/{id}/statut - changes the status of an order.
	 */
	@PutMapping("/{id}/statut")
	public ResponseEntity<Void> changerStatutCommande(@PathVariable("id") Long id,
			@RequestBody OrderStatus nouveauStatut) {
		commandeService.changeStatus(id, nouveauStatut);
		return ResponseEntity.noContent().build();
	}
}
