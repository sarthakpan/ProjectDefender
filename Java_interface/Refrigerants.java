import java.util.List;

public class Refrigerants {
	float inventoryAtBeginning, inventoryAtEnd, refrigerantPurchased, refrigerantReturned, refrigerantRereturned,
			refrigerantCharged, refrigerantDelivered, producerReturn, refrigerantSentRecycle,
			refrigerantSentDestruction;
	String refrigerantUsed;
	DataModule ob = CSVModule.init();

	public Refrigerants(float rIb, float rIe, float amount, float returned, float rereturned, float charged,
			float delivered, float preturn, float sentre, float sentde, String refUsed) {
		this.inventoryAtBeginning = rIb;
		this.inventoryAtEnd = rIe;
		this.refrigerantPurchased = amount;
		this.refrigerantReturned = returned;
		this.refrigerantRereturned = rereturned;
		this.refrigerantCharged = charged;
		this.refrigerantDelivered = delivered;
		this.producerReturn = preturn;
		this.refrigerantSentRecycle = sentre;
		this.refrigerantSentDestruction = sentde;
		this.refrigerantUsed = refUsed;
	}

	public String search(String searchTableName, String searchValue, int searchColumn) {
		String searchResult = "";

		List<List<String>> tableData = ob.getTableData(searchTableName);
		for (int i = 1; i < tableData.size(); i++) {
			if ((tableData.get(i).get(0).strip()).equals(searchValue)) {
				searchResult = tableData.get(i).get(searchColumn);
			}
		}
		if (searchResult.equals("")) {
			System.out.println("Search Failed for table: " + searchTableName + " with value: " + searchValue
					+ " in column: " + tableData.get(0).get(searchColumn));
		}
		return searchResult;
	}

	public double factorCalculate() throws NumberFormatException, Exception {
		double AF = 0.001, k;
		float AG;
		float E = inventoryAtBeginning - inventoryAtEnd;
		float I = refrigerantPurchased + refrigerantReturned + refrigerantRereturned;
		float O = refrigerantCharged + refrigerantDelivered + producerReturn + refrigerantSentRecycle
				+ refrigerantSentDestruction;
		float P = E + I - O;
		AG = Float.parseFloat(search("Refrigerants", refrigerantUsed, 5));
		k = P * AF * AG;
		return k;
	}

}
