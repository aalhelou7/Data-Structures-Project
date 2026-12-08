
package a;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;

public class Main extends Application {

	private YearNameManager manager;

	private MainLayout layout;
	private TableManager tableManager;

	private YearController yearController;
	private NameController nameController;
	private CSVManager csvManager;

	@Override
	public void start(Stage stage) {

		manager = new YearNameManager(500, 100);

		tableManager = new TableManager(manager);

		TableView<NameRecord> table = tableManager.getTable();

		layout = new MainLayout(table);

		yearController = new YearController(manager, layout, tableManager);

		nameController = new NameController(manager, layout, tableManager, yearController);

		csvManager = new CSVManager(manager, layout, yearController, nameController);

		connectButtons(stage);

		table.getSelectionModel().selectedItemProperty().addListener((observable, oldRecord, selectedRecord) -> {

			if (selectedRecord != null) {

				layout.getNameField().setText(selectedRecord.getName());

				layout.getGenderField().setText(String.valueOf(selectedRecord.getGender()));

				layout.getFrequencyField().setText(String.valueOf(selectedRecord.getFrequency()));
			}
		});

		VBox root = layout.createLayout();

		Scene scene = new Scene(root, 1100, 750);

		stage.setTitle("Name Frequency Management System");

		stage.setScene(scene);

		stage.show();

		yearController.updateNavigation();

		nameController.updateHistoryButtons();
	}

	private void connectButtons(Stage stage) {

		layout.getLoadButton().setOnAction(e -> csvManager.loadCSV(stage));

		layout.getNextButton().setOnAction(e -> yearController.nextYear());

		layout.getAddYearButton().setOnAction(e -> yearController.addYear());

		layout.getDeleteYearButton().setOnAction(e -> yearController.deleteYear());

		layout.getAddButton().setOnAction(e -> nameController.addName());

		layout.getDeleteButton().setOnAction(e -> nameController.deleteName());

		layout.getUpdateButton().setOnAction(e -> nameController.updateName());

		layout.getUndoButton().setOnAction(e -> nameController.undo());

		layout.getRedoButton().setOnAction(e -> nameController.redo());

		layout.getSearchButton().setOnAction(e -> nameController.searchFrequency());

		layout.getShowAllButton().setOnAction(e -> nameController.showAllNames());
	}

	public static void main(String[] args) {
		launch(args);
	}
}
