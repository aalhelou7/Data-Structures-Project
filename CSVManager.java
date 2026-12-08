
package a;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class CSVManager {

	private YearNameManager manager;
	private MainLayout layout;
	private YearController yearController;
	private NameController nameController;

	public CSVManager(YearNameManager manager, MainLayout layout, YearController yearController,
			NameController nameController) {

		this.manager = manager;
		this.layout = layout;
		this.yearController = yearController;
		this.nameController = nameController;
	}

	public void loadCSV(Stage stage) {

		FileChooser fileChooser = new FileChooser();

		fileChooser.setTitle("Select CSV File");

		fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));

		File file = fileChooser.showOpenDialog(stage);

		if (file == null)
			return;

		int loadedRecords = 0;
		int invalidRecords = 0;

		try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

			String line;

			while ((line = reader.readLine()) != null) {

				if (line.trim().isEmpty())
					continue;

				String[] parts = line.split(",", -1);

				if (parts.length != 4) {
					invalidRecords++;
					continue;
				}

				try {

					int year = Integer.parseInt(parts[0].trim());

					String name = parts[1].trim();

					String genderText = parts[2].trim();

					int frequency = Integer.parseInt(parts[3].trim());

					if (genderText.length() != 1) {
						invalidRecords++;
						continue;
					}

					char gender = genderText.charAt(0);

					boolean loaded = manager.loadName(year, name, gender, frequency);

					if (loaded)
						loadedRecords++;
					else
						invalidRecords++;

				} catch (NumberFormatException e) {

					invalidRecords++;

				} catch (IllegalArgumentException e) {

					invalidRecords++;
				}
			}

			yearController.setFirstYear();

			nameController.updateHistoryButtons();

			layout.getStatusLabel().setText(
					"CSV Loading Finished. Loaded: " + loadedRecords + " | Invalid or Duplicate: " + invalidRecords);

		} catch (IOException e) {

			layout.getStatusLabel().setText("Error reading file: " + e.getMessage());
		}
	}
}
