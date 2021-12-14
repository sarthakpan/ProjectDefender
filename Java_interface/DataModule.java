import java.util.List;

public interface DataModule {
	static List<List<String>> readData(String fileName) {
		System.out.print("Funcition for reading Table!");
		return null;
	}

	void getTableNames();

	List<List<String>> getTableData(String tableName);

	static void init() {
		System.out.print("Funcition for Object Initialization!");
	}

}
