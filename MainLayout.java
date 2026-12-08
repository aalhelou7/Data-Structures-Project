
package a;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class MainLayout {

	private Label yearLabel, countLabel, statusLabel;

	private TextField nameField, genderField, frequencyField;
	private TextField yearField, queryFirstField, querySecondField;

	private ComboBox<String> queryType;

	private Button loadButton, nextButton;
	private Button addYearButton, deleteYearButton;
	private Button addButton, deleteButton, updateButton;
	private Button undoButton, redoButton;
	private Button searchButton, showAllButton;

	private TableView<NameRecord> table;

	public MainLayout(TableView<NameRecord> table) {
		this.table = table;
		createControls();
	}

	private void createControls() {

		yearLabel = new Label("Selected Year: None");
		yearLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

		countLabel = new Label("Number of Names: 0");

		statusLabel = new Label("Ready");
		statusLabel.setStyle("-fx-text-fill: blue;");

		nameField = new TextField();
		nameField.setPromptText("Name");

		genderField = new TextField();
		genderField.setPromptText("Gender M/F");
		genderField.setPrefWidth(100);

		frequencyField = new TextField();
		frequencyField.setPromptText("Frequency");

		yearField = new TextField();
		yearField.setPromptText("Enter year");
		yearField.setPrefWidth(100);

		queryFirstField = new TextField();
		queryFirstField.setPromptText("Frequency");

		querySecondField = new TextField();
		querySecondField.setPromptText("Second value");
		querySecondField.setVisible(false);
		querySecondField.setManaged(false);

		queryType = new ComboBox<>();
		queryType.getItems().addAll("Greater Than", "Less Than", "Equal To", "Within Range");
		queryType.setValue("Greater Than");

		queryType.setOnAction(e -> {
			boolean range = queryType.getValue().equals("Within Range");

			querySecondField.setVisible(range);
			querySecondField.setManaged(range);

			if (range)
				queryFirstField.setPromptText("Minimum");
			else
				queryFirstField.setPromptText("Frequency");
		});

		loadButton = new Button("Load CSV File");
		nextButton = new Button("Next Year");

		addYearButton = new Button("Add Year");
		deleteYearButton = new Button("Delete Year");

		addButton = new Button("Add Name");
		deleteButton = new Button("Delete Selected");
		updateButton = new Button("Update Selected");

		undoButton = new Button("Undo");
		redoButton = new Button("Redo");

		searchButton = new Button("Search");
		showAllButton = new Button("Show All Names");
	}

	public VBox createLayout() {

		Label title = new Label("Year-Based Name Frequency Management System");
		title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

		HBox fileBox = new HBox(10, loadButton);
		fileBox.setAlignment(Pos.CENTER_LEFT);

		HBox yearBox = new HBox(10, nextButton, yearLabel, countLabel);
		yearBox.setAlignment(Pos.CENTER_LEFT);

		HBox yearManagementBox = new HBox(10, yearField, addYearButton, deleteYearButton);
		yearManagementBox.setAlignment(Pos.CENTER_LEFT);

		HBox operationBox = new HBox(10, nameField, genderField, frequencyField, addButton, deleteButton, updateButton);
		operationBox.setAlignment(Pos.CENTER_LEFT);

		HBox historyBox = new HBox(10, undoButton, redoButton);
		historyBox.setAlignment(Pos.CENTER_LEFT);

		HBox queryBox = new HBox(10, queryType, queryFirstField, querySecondField, searchButton, showAllButton);
		queryBox.setAlignment(Pos.CENTER_LEFT);

		VBox root = new VBox(12);
		root.setPadding(new Insets(15));

		root.getChildren().addAll(title, new Separator(), fileBox, new Separator(), yearBox, yearManagementBox,
				new Separator(), table, new Separator(), new Label("Name Management"), operationBox, new Separator(),
				new Label("Undo / Redo"), historyBox, new Separator(), new Label("Frequency Queries"), queryBox,
				new Separator(), statusLabel);

		VBox.setVgrow(table, Priority.ALWAYS);

		return root;
	}

	public Label getYearLabel() {
		return yearLabel;
	}

	public Label getCountLabel() {
		return countLabel;
	}

	public Label getStatusLabel() {
		return statusLabel;
	}

	public TextField getNameField() {
		return nameField;
	}

	public TextField getGenderField() {
		return genderField;
	}

	public TextField getFrequencyField() {
		return frequencyField;
	}

	public TextField getYearField() {
		return yearField;
	}

	public TextField getQueryFirstField() {
		return queryFirstField;
	}

	public TextField getQuerySecondField() {
		return querySecondField;
	}

	public ComboBox<String> getQueryType() {
		return queryType;
	}

	public Button getLoadButton() {
		return loadButton;
	}

	public Button getNextButton() {
		return nextButton;
	}

	public Button getAddYearButton() {
		return addYearButton;
	}

	public Button getDeleteYearButton() {
		return deleteYearButton;
	}

	public Button getAddButton() {
		return addButton;
	}

	public Button getDeleteButton() {
		return deleteButton;
	}

	public Button getUpdateButton() {
		return updateButton;
	}

	public Button getUndoButton() {
		return undoButton;
	}

	public Button getRedoButton() {
		return redoButton;
	}

	public Button getSearchButton() {
		return searchButton;
	}

	public Button getShowAllButton() {
		return showAllButton;
	}
}
