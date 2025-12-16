package fr.cci.tpjava.front.api;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.cci.tpjava.front.model.Order;
import fr.cci.tpjava.front.model.OrderStatus;
import fr.cci.tpjava.front.model.Product;
import javafx.concurrent.Task;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ApiClient {

	private final String baseUrl = "http://localhost:8080";
	private final HttpClient httpClient = HttpClient.newHttpClient();
	private final ObjectMapper objectMapper = new ObjectMapper();

	/**
	 * Builds a Task that fetches all products from the backend.
	 */
	public Task<List<Product>> loadProductsTask() {
		return new Task<>() {
			@Override
			protected List<Product> call() throws Exception {
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(baseUrl + "/produits")).GET().build();
				HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
				if (response.statusCode() >= 200 && response.statusCode() < 300) {
					return objectMapper.readValue(response.body(), new TypeReference<List<Product>>() {
					});
				}
				throw new IllegalStateException("Failed to load products: " + response.statusCode());
			}
		};
	}

	/**
	 * Builds a Task that fetches all orders from the backend.
	 */
	public Task<List<Order>> loadOrdersTask() {
		return new Task<>() {
			@Override
			protected List<Order> call() throws Exception {
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(baseUrl + "/commandes")).GET().build();
				HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
				if (response.statusCode() >= 200 && response.statusCode() < 300) {
					return objectMapper.readValue(response.body(), new TypeReference<List<Order>>() {
					});
				}
				throw new IllegalStateException("Failed to load orders: " + response.statusCode());
			}
		};
	}

	/**
	 * Builds a Task that sends a status update for a given order.
	 */
	public Task<Void> updateOrderStatusTask(Long id, OrderStatus status) {
		return new Task<>() {
			@Override
			protected Void call() throws Exception {
				String body = objectMapper.writeValueAsString(status);
				HttpRequest request = HttpRequest.newBuilder().uri(URI.create(baseUrl + "/commandes/" + id + "/statut"))
						.PUT(HttpRequest.BodyPublishers.ofString(body)).header("Content-Type", "application/json")
						.build();
				HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
				if (response.statusCode() >= 200 && response.statusCode() < 300) {
					// Le back renvoie 204 No Content, on ne lit pas de corps
					return null;
				}
				throw new IllegalStateException("Failed to update order status: " + response.statusCode());
			}
		};
	}
}
