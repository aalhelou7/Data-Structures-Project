
package a;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

public class NameController {

	private YearNameManager manager;
	private MainLayout layout;
	private TableManager tableManager;
	private YearController yearController;

	public NameController(YearNameManager manager, MainLayout layout, TableManager tableManager,
			YearController yearController) {

		this.manager = manager;
		this.layout = layout;
		this.tableManager = tableManager;
		this.yearController = yearController;
	}

	public void addName() {

		if (yearController.getCurrentYearIndex() == 0) {
			showMessage("Please select a year first.");
			return;
		}

		try {

			int year = yearController.getCurrentYear();

			String name = layout.getNameField().getText().trim();

			String genderText = layout.getGenderField().getText().trim();

			int frequency = Integer.parseInt(layout.getFrequencyField().getText().trim());

			if (genderText.length() != 1) {
				showMessage("Gender must be M or F.");
				return;
			}

			char gender = genderText.charAt(0);

			boolean added = manager.addName(year, name, gender, frequency);

			if (added) {

				refresh();

				clearFields();

				showMessage("Name added successfully.");

			} else {

				showMessage("Could not add name. Check the data, duplicate records, or Undo capacity.");
			}

		} catch (NumberFormatException e) {

			showMessage("Frequency must be a valid number.");
		}
	}

	public void deleteName() {

		NameRecord selected = tableManager.getSelectedRecord();

		if (selected == null) {
			showMessage("Please select a name first.");
			return;
		}

		int year = yearController.getCurrentYear();

		Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

		alert.setTitle("Delete Name");
		alert.setHeaderText("Delete " + selected.getName() + "?");
		alert.setContentText("Are you sure?");

		if (alert.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK)
			return;

		boolean deleted = manager.deleteName(year, selected.getName(), selected.getGender());

		if (deleted) {

			refresh();

			clearFields();

			showMessage("Name deleted successfully.");

		} else {

			showMessage("Could not delete name.");
		}
	}

	public void updateName() {

		NameRecord selected = tableManager.getSelectedRecord();

		if (selected == null) {
			showMessage("Please select a name first.");
			return;
		}

		try {

			int year = yearController.getCurrentYear();

			String oldName = selected.getName();
			char oldGender = selected.getGender();

			String newName = layout.getNameField().getText().trim();

			String genderText = layout.getGenderField().getText().trim();

			int newFrequency = Integer.parseInt(layout.getFrequencyField().getText().trim());

			if (genderText.length() != 1) {
				showMessage("Gender must be M or F.");
				return;
			}

			char newGender = genderText.charAt(0);

			boolean updated = manager.updateName(year, oldName, oldGender, newName, newGender, newFrequency);

			if (updated) {

				refresh();

				clearFields();

				showMessage("Name updated successfully.");

			} else {

				showMessage("Could not update name. Check the data or Undo capacity.");
			}

		} catch (NumberFormatException e) {

			showMessage("Frequency must be a valid number.");
		}
	}

	public void undo() {

		boolean success = manager.undo();

		if (success) {

			refresh();

			showMessage("Undo completed.");

		} else {

			showMessage("Undo was not completed.");
		}

		updateHistoryButtons();
	}

	public void redo() {

		boolean success = manager.redo();

		if (success) {

			refresh();

			showMessage("Redo completed.");

		} else {

			showMessage("Redo was not completed.");
		}

		updateHistoryButtons();
	}

	public void updateHistoryButtons() {

		layout.getUndoButton().setDisable(!manager.canUndo());

		layout.getRedoButton().setDisable(!manager.canRedo());
	}

	public void searchFrequency() {

		if (yearController.getCurrentYearIndex() == 0) {
			showMessage("Please select a year first.");
			return;
		}

		try {

			int firstValue = Integer.parseInt(layout.getQueryFirstField().getText().trim());

			int secondValue = 0;

			String type = layout.getQueryType().getValue();

			if (type.equals("Within Range")) {

				secondValue = Integer.parseInt(layout.getQuerySecondField().getText().trim());

				if (firstValue > secondValue) {
					showMessage("Invalid range.");
					return;
				}
			}

			CircularDoublyLinkedList list = manager.getNameListAtIndex(yearController.getCurrentYearIndex());

			tableManager.clearTable();

			for (int i = 0; i < list.getSize(); i++) {

				NameRecord record = list.get(i);

				int frequency = record.getFrequency();

				boolean matches = false;

				switch (type) {

				case "Greater Than":
					matches = frequency > firstValue;
					break;

				case "Less Than":
					matches = frequency < firstValue;
					break;

				case "Equal To":
					matches = frequency == firstValue;
					break;

				case "Within Range":
					matches = frequency >= firstValue && frequency <= secondValue;
					break;
				}

				if (matches)
					tableManager.addRecord(record);
			}

			showMessage("Query completed. Results: " + tableManager.getTableDataSize());

		} catch (NumberFormatException e) {

			showMessage("Please enter valid frequency values.");
		}
	}

	public void showAllNames() {
		refresh();
	}

	public void clearFields() {

		layout.getNameField().clear();
		layout.getGenderField().clear();
		layout.getFrequencyField().clear();

		tableManager.clearSelection();
	}

	private void refresh() {

		yearController.refresh();

		updateHistoryButtons();
	}

	private void showMessage(String message) {
		layout.getStatusLabel().setText(message);
	}
}
