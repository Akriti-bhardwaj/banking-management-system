package com.bank.ui;

import com.bank.models.*;
import com.bank.services.Bank;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.HashMap;
import java.util.Map;

public class Dashboard {
    private Bank bank;
    private BorderPane root;
    private FlowPane accountsContainer;
    private PieChart pieChart;
    private LineChart<String, Number> lineChart;
    private Label totalBalanceLabel;
    private StackPane toastContainer;

    public Dashboard(Bank bank) {
        this.bank = bank;
        root = new BorderPane();
        root.getStyleClass().add("dashboard-root");
        toastContainer = new StackPane();
        toastContainer.setPickOnBounds(false); // Let clicks pass through
        toastContainer.setAlignment(Pos.BOTTOM_RIGHT);
        toastContainer.setPadding(new Insets(20));

        StackPane mainLayer = new StackPane(root, toastContainer);
        Scene scene = new Scene(mainLayer, 1200, 800);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());

        initUI();
    }

    public Scene getScene() {
        return (Scene) root.getParent().getScene();
    }

    private void initUI() {
        // Sidebar
        VBox sidebar = new VBox(20);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPadding(new Insets(30, 20, 20, 20));
        
        Label logoLabel = new Label("YourBank");
        logoLabel.getStyleClass().add("logo-text");
        
        Button dashboardBtn = new Button("Dashboard");
        Button exportBtn = new Button("Export CSV Report");
        Button newAccBtn = new Button("Add Sample Transaction");
        
        dashboardBtn.getStyleClass().addAll("nav-btn", "nav-btn-active");
        exportBtn.getStyleClass().add("nav-btn");
        newAccBtn.getStyleClass().add("nav-btn");

        exportBtn.setOnAction(e -> {
            String path = bank.exportReport();
            if (path != null) {
                showToast("Exported to:\n" + path, "success");
            } else {
                showToast("Export Failed!", "error");
            }
        });

        newAccBtn.setOnAction(e -> simulateRandomTransaction());

        sidebar.getChildren().addAll(logoLabel, dashboardBtn, exportBtn, newAccBtn);
        root.setLeft(sidebar);

        // Topbar
        HBox topbar = new HBox(20);
        topbar.getStyleClass().add("topbar");
        topbar.setAlignment(Pos.CENTER_LEFT);
        topbar.setPadding(new Insets(20, 40, 20, 40));

        TextField searchField = new TextField();
        searchField.setPromptText("Search by Account ID or Type...");
        searchField.getStyleClass().add("search-field");
        searchField.setPrefWidth(400);

        searchField.textProperty().addListener((obs, oldText, newText) -> {
            filterAccounts(newText);
        });

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Circle avatar = new Circle(20, Color.web("#38bdf8"));
        Label userName = new Label("Admin View");
        userName.getStyleClass().add("user-name");

        topbar.getChildren().addAll(searchField, spacer, avatar, userName);
        root.setTop(topbar);

        // Main Content Area
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setFitToWidth(true);
        scrollPane.getStyleClass().add("main-scroll");

        VBox contentBox = new VBox(30);
        contentBox.setPadding(new Insets(40));

        // Stat Cards
        HBox statCardsBox = new HBox(30);
        
        VBox totalBalCard = createStatCard("Total Bank Balance", "$0.00", "stat-card-gold");
        totalBalanceLabel = (Label) totalBalCard.getChildren().get(1);
        VBox totalAccCard = createStatCard("Active Accounts", String.valueOf(bank.getAccounts().size()), "stat-card-blue");
        
        statCardsBox.getChildren().addAll(totalBalCard, totalAccCard);

        // Charts HBox
        HBox chartsBox = new HBox(30);
        
        // Line Chart setup
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("System Balance History");
        lineChart.getStyleClass().add("custom-chart");
        
        // Pie Chart setup
        pieChart = new PieChart();
        pieChart.setTitle("Account Distribution");
        pieChart.getStyleClass().add("custom-pie");

        VBox.setVgrow(chartsBox, Priority.ALWAYS);
        HBox.setHgrow(lineChart, Priority.ALWAYS);
        HBox.setHgrow(pieChart, Priority.ALWAYS);
        
        chartsBox.getChildren().addAll(lineChart, pieChart);

        // Accounts Grid
        Label accountsLabel = new Label("All Accounts");
        accountsLabel.getStyleClass().add("section-title");

        accountsContainer = new FlowPane(20, 20);
        
        contentBox.getChildren().addAll(statCardsBox, chartsBox, accountsLabel, accountsContainer);
        scrollPane.setContent(contentBox);
        root.setCenter(scrollPane);

        updateDashboard();
    }

    private VBox createStatCard(String title, String value, String styleClass) {
        VBox card = new VBox(10);
        card.getStyleClass().addAll("stat-card", styleClass);
        card.setPadding(new Insets(20));
        card.setPrefWidth(250);

        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("stat-title");
        Label valLabel = new Label(value);
        valLabel.getStyleClass().add("stat-value");

        card.getChildren().addAll(titleLabel, valLabel);

        // Simple scale animation on hover
        card.setOnMouseEntered(e -> {
            card.setScaleX(1.05);
            card.setScaleY(1.05);
        });
        card.setOnMouseExited(e -> {
            card.setScaleX(1.0);
            card.setScaleY(1.0);
        });

        return card;
    }

    private void updateDashboard() {
        accountsContainer.getChildren().clear();
        double totalBalance = 0;

        Map<String, Integer> typeCount = new HashMap<>();

        for (Account a : bank.getAccounts()) {
            totalBalance += a.getBalance();
            typeCount.put(a.getAccountType(), typeCount.getOrDefault(a.getAccountType(), 0) + 1);
            
            VBox accCard = createAccountCard(a);
            accountsContainer.getChildren().add(accCard);
            
            // Staggered fade in
            FadeTransition ft = new FadeTransition(Duration.millis(500), accCard);
            ft.setFromValue(0);
            ft.setToValue(1);
            ft.play();
        }

        totalBalanceLabel.setText(String.format("$%.2f", totalBalance));

        // Update Pie Chart
        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();
        for (Map.Entry<String, Integer> entry : typeCount.entrySet()) {
            pieData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }
        pieChart.setData(pieData);

        // Update Line Chart (mock history logic)
        lineChart.getData().clear();
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Gross Balance");
        series.getData().add(new XYChart.Data<>("Jan", totalBalance * 0.7));
        series.getData().add(new XYChart.Data<>("Feb", totalBalance * 0.8));
        series.getData().add(new XYChart.Data<>("Mar", totalBalance * 0.9));
        series.getData().add(new XYChart.Data<>("Apr", totalBalance));
        lineChart.getData().add(series);
    }

    private void filterAccounts(String query) {
        String lowerQuery = query.toLowerCase();
        for (javafx.scene.Node node : accountsContainer.getChildren()) {
            VBox card = (VBox) node;
            String textContext = card.getAccessibleText() != null ? card.getAccessibleText().toLowerCase() : "";
            if (textContext.contains(lowerQuery)) {
                card.setManaged(true);
                card.setVisible(true);
            } else {
                card.setManaged(false);
                card.setVisible(false);
            }
        }
    }

    private VBox createAccountCard(Account account) {
        VBox card = new VBox(15);
        card.getStyleClass().add("account-card");
        
        // Store for search
        card.setAccessibleText(account.getAccountId() + " " + account.getAccountType());

        // Color coding by type
        if (account instanceof SavingsAccount) card.getStyleClass().add("card-savings");
        else if (account instanceof CurrentAccount) card.getStyleClass().add("card-current");
        else if (account instanceof LoanAccount) card.getStyleClass().add("card-loan");
        else if (account instanceof FixedDepositAccount) card.getStyleClass().add("card-fd");

        Label typeLabel = new Label(account.getAccountType());
        typeLabel.getStyleClass().add("acc-type-label");
        
        Label idLabel = new Label(account.getAccountId());
        idLabel.getStyleClass().add("acc-id-label");
        
        Label balLabel = new Label(String.format("$%.2f", account.getBalance()));
        balLabel.getStyleClass().add("acc-bal-label");

        Customer c = bank.getCustomerById(account.getCustomerId());
        String cName = c != null ? c.getName() : "Unknown";
        Label nameLabel = new Label("Owner: " + cName);
        nameLabel.getStyleClass().add("acc-owner-label");

        Button actionBtn = new Button("View Details");
        actionBtn.getStyleClass().add("action-btn");
        
        card.getChildren().addAll(typeLabel, idLabel, balLabel, nameLabel, actionBtn);

        // Optional hover effect
        card.setOnMouseEntered(e -> {
            card.setTranslateY(-5);
        });
        card.setOnMouseExited(e -> {
            card.setTranslateY(0);
        });

        return card;
    }

    public void showToast(String message, String type) {
        Label toast = new Label(message);
        toast.getStyleClass().addAll("toast", "toast-" + type);
        
        toastContainer.getChildren().add(toast);

        TranslateTransition inTrans = new TranslateTransition(Duration.millis(300), toast);
        inTrans.setFromY(50);
        inTrans.setToY(0);

        FadeTransition inFade = new FadeTransition(Duration.millis(300), toast);
        inFade.setFromValue(0);
        inFade.setToValue(1);

        inTrans.play();
        inFade.play();

        new Thread(() -> {
            try {
                Thread.sleep(3000);
                Platform.runLater(() -> {
                    FadeTransition outFade = new FadeTransition(Duration.millis(300), toast);
                    outFade.setFromValue(1);
                    outFade.setToValue(0);
                    outFade.setOnFinished(e -> toastContainer.getChildren().remove(toast));
                    outFade.play();
                });
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private void simulateRandomTransaction() {
        if (bank.getAccounts().isEmpty()) return;
        
        int rIndex = (int)(Math.random() * bank.getAccounts().size());
        Account acc = bank.getAccounts().get(rIndex);
        double amt = Math.round(Math.random() * 500 * 100.0) / 100.0;
        
        // POLYMORPHISM IN ACTION: This will call the overloaded deposit method
        acc.deposit(amt);
        Transaction t = new Transaction(acc.getAccountId(), "Deposit", amt, "Random UI Deposit");
        bank.processTransaction(t);
        
        updateDashboard();
        showToast("Deposited $" + amt + " to " + acc.getAccountId(), "success");
    }
}
