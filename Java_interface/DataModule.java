import java.io.File;
import java.util.List;

public interface DataModule {
	static List<List<String>> readCsvFile(String fileName) throws Exception {
		System.out.print("Funcition for reading files!");
		return null;
	}

	static File[] getFileNames(String dirName) {
		System.out.print("Funcition for getting file names!");
		return null;
	}

	void getTableNames();

	List<List<String>> getTableData(String tableName);

	static void init() {
		System.out.print("Funcition for Object Initialization!");
	}

}
