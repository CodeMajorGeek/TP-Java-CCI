package fr.cci.tpjava.front;

import java.util.List;

import fr.cci.tpjava.front.api.ApiClient;
import fr.cci.tpjava.front.model.Order;
import fr.cci.tpjava.front.model.OrderStatus;
import fr.cci.tpjava.front.model.Product;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class MainViewController {

	@FXML
	private TableView<Product> productsTable;

	@FXML
	private TableColumn<Product, String> productNameColumn;

	@FXML
	private TableColumn<Product, String> productPriceColumn;

	@FXML
	private TableView<Order> ordersTable;

	@FXML
	private TableColumn<Order, String> orderIdColumn;

	@FXML
	private TableColumn<Order, String> orderTotalColumn;

	@FXML
	private TableColumn<Order, String> orderStatusColumn;

	@FXML
	private Button markPaidButton;

	@FXML
	private Button markCancelledButton;

	@FXML
	private Button viewOrderButton;

	@FXML
	private Label messageLabel;

	private final ObservableList<Product> products = FXCollections.observableArrayList();
	private final ObservableList<Order> orders = FXCollections.observableArrayList();
	private final ApiClient apiClient = new ApiClient();

	/**
	 * Called by JavaFX after the FXML has been loaded.
	 * I use it to configure the tables and trigger the initial data load.
	 */
	@FXML
	private void initialize() {
		configureTables();
		loadProducts();
		loadOrders();
	}

	/**
	 * Set up the columns for both tables (products and orders).
	 */
	private void configureTables() {
		productNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
		productPriceColumn.setCellValueFactory(cellData -> {
			Double price = cellData.getValue().getPrice();
			String text = price == null ? "" : String.format("%.2f €", price);
			return new SimpleStringProperty(text);
		});
		productsTable.setItems(products);

		orderIdColumn.setCellValueFactory(cellData -> {
			Long id = cellData.getValue().getId();
			return new SimpleStringProperty(id == null ? "" : String.valueOf(id));
		});
		orderTotalColumn.setCellValueFactory(cellData -> {
			Double total = cellData.getValue().getTotal();
			String text = total == null ? "" : String.format("%.2f €", total);
			return new SimpleStringProperty(text);
		});
		orderStatusColumn.setCellValueFactory(cellData -> {
			OrderStatus status = cellData.getValue().getStatus();
			String text = status == null ? "" : status.toString();
			return new SimpleStringProperty(text);
		});
		ordersTable.setItems(orders);
	}

	/**
	 * Loads the product list from the REST API in a background Task.
	 */
	private void loadProducts() {
		setMessage("Chargement des produits...");
		Task<List<Product>> task = apiClient.loadProductsTask();
		task.setOnSucceeded(_ -> {
			products.setAll(task.getValue());
			setMessage("Produits chargés.");
		});
		task.setOnFailed(_ -> setMessage("Erreur lors du chargement des produits."));
		new Thread(task).start();
	}

	/**
	 * Loads the orders from the REST API in a background Task.
	 */
	private void loadOrders() {
		setMessage("Chargement des commandes...");
		Task<List<Order>> task = apiClient.loadOrdersTask();
		task.setOnSucceeded(_ -> {
			orders.setAll(task.getValue());
			setMessage("Commandes chargées.");
		});
		task.setOnFailed(_ -> setMessage("Erreur lors du chargement des commandes."));
		new Thread(task).start();
	}

	@FXML
	private void onMarkPaid() {
		updateSelectedOrderStatus(OrderStatus.ACCEPTED);
	}

	@FXML
	private void onMarkCancelled() {
		updateSelectedOrderStatus(OrderStatus.CANCELED);
	}

	/**
	 * Shows a simple dialog with the content of the selected order.
	 */
	@FXML
	private void onViewOrder() {
		Order selected = ordersTable.getSelectionModel().getSelectedItem();
		if (selected == null) {
			setMessage("Sélectionnez une commande.");
			return;
		}

		StringBuilder content = new StringBuilder();
		if (selected.getProducts() == null || selected.getProducts().isEmpty()) {
			content.append("Aucun produit dans cette commande.");
		} else {
			for (Product p : selected.getProducts()) {
				if (p == null) {
					continue;
				}
				content.append("- ").append(p.getName() != null ? p.getName() : "Produit sans nom");
				if (p.getUnitPrice() != null) {
					content.append(" (").append(String.format("%.2f €", p.getUnitPrice())).append(")");
				}
				content.append("\n");
			}
		}

		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Détail de la commande");
		alert.setHeaderText("Commande n° " + selected.getId());
		alert.setContentText(content.toString());
		alert.showAndWait();
	}

	/**
	 * Sends a status change for the selected order and refreshes the list.
	 */
	private void updateSelectedOrderStatus(OrderStatus status) {
		Order selected = ordersTable.getSelectionModel().getSelectedItem();
		if (selected == null || selected.getId() == null) {
			setMessage("Sélectionnez une commande.");
			return;
		}
		setMessage("Mise à jour de la commande...");
		Task<Void> task = apiClient.updateOrderStatusTask(selected.getId(), status);
		task.setOnSucceeded(_ -> {
			loadOrders();
			setMessage("Commande mise à jour (liste rechargée).");
		});
		task.setOnFailed(_ -> setMessage("Erreur lors de la mise à jour de la commande."));
		new Thread(task).start();
	}

	private void setMessage(String text) {
		if (messageLabel != null) {
			messageLabel.setText(text);
		}
	}
}
