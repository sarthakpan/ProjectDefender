import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;

import com.opencsv.CSVReader;

public class CSVModule implements DataModule {

	public static List<List<String>> readData(String fileName) {
		List<List<String>> records = new ArrayList<List<String>>();
		try (CSVReader csvReader = new CSVReader(new FileReader(fileName));) {
			String[] values = null;
			while ((values = csvReader.readNext()) != null) {
				records.add(Arrays.asList(values));
			}
		} catch (Exception e) {
			System.out.print("File Read Error!\n" + e);
		}
		return records;
	}

	public static File[] getFileNames(String dirName) {
		File folder = new File(dirName);
		File[] listOfFiles = folder.listFiles();

		return listOfFiles;
	}

	// Global
	Hashtable<String, List<List<String>>> db = new Hashtable<String, List<List<String>>>();// {'Mobile
																							// Combustion':<LIST>,'Purchased
																							// Electricity':<LIST>}

	// Constructor
	CSVModule(Hashtable<String, List<List<String>>> data) {
		this.db = data;
		// getTableNames();
	}

	// Display Table Names
	public void getTableNames() {
		Enumeration tableNames = db.keys();
		System.out.println("Table Names are:");
		while (tableNames.hasMoreElements()) {
			System.out.println(tableNames.nextElement());
		}
	}

	// Get Table Data
	public List<List<String>> getTableData(String tableName) {
		return db.get(tableName);
	}

	public static CSVModule init() {
		Hashtable<String, List<List<String>>> temp = new Hashtable<String, List<List<String>>>();
		File[] fileList = getFileNames("./Data/");
		for (File file : fileList) {
			try {
				temp.put(file.getName().split("[.]")[0], readData(file.getPath()));
			} catch (Exception e) {
				System.out.print(e);
			}
		}
		CSVModule ob = new CSVModule(temp);
		return ob;
	}

	public static void main(String[] args) throws Exception {
		Hashtable<String, List<List<String>>> temp = new Hashtable<String, List<List<String>>>();

		CSVModule ob = new CSVModule(temp);

		File[] fileList = ob.getFileNames("./Data/");
		for (File file : fileList) {
			temp.put(file.getName().split("[.]")[0], ob.readData(file.getPath()));
		}

//		ob.getTableNames();
		System.out.println(ob.getTableData("Conversions"));
	}
}
