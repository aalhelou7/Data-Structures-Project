
package a;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class YearController {

	private YearNameManager manager;
	private MainLayout layout;
	private TableManager tableManager;

	private int currentYearIndex = 0;

	public YearController(YearNameManager manager, MainLayout layout, TableManager tableManager) {

		this.manager = manager;
		this.layout = layout;
		this.tableManager = tableManager;

		updateNavigation();
	}

	public void addYear() {

		try {

			int year = Integer.parseInt(layout.getYearField().getText().trim());

			boolean inserted = manager.insertYear(year);

			if (inserted) {

				if (currentYearIndex == 0)
					currentYearIndex = manager.searchYear(year);

				refresh();

				showMessage("Year added successfully.");

			} else {

				showMessage("Year already exists or Cursor Array is full.");
			}

		} catch (NumberFormatException e) {

			showMessage("Please enter a valid year.");
		}
	}

	public void deleteYear() {

		if (currentYearIndex == 0) {
			showMessage("No year selected.");
			return;
		}

		int year = manager.getYearAtIndex(currentYearIndex);

		Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

		alert.setTitle("Delete Year");
		alert.setHeaderText("Delete year " + year + "?");
		alert.setContentText("All names in this year will be deleted.");

		if (alert.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK)
			return;

		boolean deleted = manager.deleteYear(year);

		if (deleted) {

			currentYearIndex = manager.getFirstYearIndex();

			refresh();

			showMessage("Year deleted successfully.");

		} else {

			showMessage("Could not delete year.");
		}
	}

	public void nextYear() {

		if (manager.getYearCount() == 0)
			return;

		int nextIndex = manager.getNextYearIndex(currentYearIndex);

		if (nextIndex == 0)
			currentYearIndex = manager.getFirstYearIndex();
		else
			currentYearIndex = nextIndex;

		refresh();
	}

	public void updateNavigation() {

		if (currentYearIndex == 0) {

			layout.getYearLabel().setText("Selected Year: None");

			layout.getCountLabel().setText("Number of Names: 0");

			layout.getNextButton().setDisable(true);

			tableManager.clearTable();

			return;
		}

		int year = manager.getYearAtIndex(currentYearIndex);

		CircularDoublyLinkedList list = manager.getNameListAtIndex(currentYearIndex);

		layout.getYearLabel().setText("Selected Year: " + year);

		layout.getCountLabel().setText("Number of Names: " + list.getSize());

		layout.getNextButton().setDisable(false);
	}

	public void refresh() {

		tableManager.refreshTable(currentYearIndex);

		updateNavigation();
	}

	public int getCurrentYearIndex() {
		return currentYearIndex;
	}

	public int getCurrentYear() {

		if (currentYearIndex == 0)
			return -1;

		return manager.getYearAtIndex(currentYearIndex);
	}

	public void setFirstYear() {

		currentYearIndex = manager.getFirstYearIndex();

		refresh();
	}

	private void showMessage(String message) {
		layout.getStatusLabel().setText(message);
	}
}
