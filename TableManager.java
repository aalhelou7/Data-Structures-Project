
package a;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class TableManager {

	private YearNameManager manager;
	private TableView<NameRecord> table;
	private ObservableList<NameRecord> tableData;

	public TableManager(YearNameManager manager) {

		this.manager = manager;

		table = new TableView<>();
		tableData = FXCollections.observableArrayList();

		table.setItems(tableData);

		createTable();
	}

	private void createTable() {

		TableColumn<NameRecord, String> nameColumn = new TableColumn<>("Name");

		nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));

		TableColumn<NameRecord, Character> genderColumn = new TableColumn<>("Gender");

		genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));

		TableColumn<NameRecord, Integer> frequencyColumn = new TableColumn<>("Frequency");

		frequencyColumn.setCellValueFactory(new PropertyValueFactory<>("frequency"));

		nameColumn.setPrefWidth(400);
		genderColumn.setPrefWidth(200);
		frequencyColumn.setPrefWidth(200);

		table.getColumns().addAll(nameColumn, genderColumn, frequencyColumn);

		table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
	}

	public void refreshTable(int yearIndex) {

		tableData.clear();

		if (yearIndex == 0)
			return;

		CircularDoublyLinkedList list = manager.getNameListAtIndex(yearIndex);

		if (list == null)
			return;

		for (int i = 0; i < list.getSize(); i++) {

			NameRecord record = list.get(i);

			if (record != null)
				tableData.add(record);
		}

		table.refresh();
	}

	public void showRecords(CircularDoublyLinkedList list) {

		tableData.clear();

		if (list == null)
			return;

		for (int i = 0; i < list.getSize(); i++) {

			NameRecord record = list.get(i);

			if (record != null)
				tableData.add(record);
		}

		table.refresh();
	}

	public void clearTable() {
		tableData.clear();
	}

	public TableView<NameRecord> getTable() {
		return table;
	}

	public NameRecord getSelectedRecord() {
		return table.getSelectionModel().getSelectedItem();
	}

	public void clearSelection() {
		table.getSelectionModel().clearSelection();
	}

	public void addRecord(NameRecord record) {
		tableData.add(record);
		table.refresh();
	}

	public int getTableDataSize() {
		return tableData.size();
	}

}
