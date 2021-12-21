package first.formule;

import java.util.List;

import first.controller.BaseController;

public class RefrigerantsFormule {
	float inventoryAtBeginning, inventoryAtEnd, refrigerantPurchased, refrigerantReturned, refrigerantRereturned,
			refrigerantCharged, refrigerantDelivered, producerReturn, refrigerantSentRecycle,
			refrigerantSentDestruction, capPartialCharge, densPartialCharge, densFullCharge;
	String refrigerantUsed;
	BaseController ob = new BaseController();

	public RefrigerantsFormule(float rIb, float rIe, float amount, float returned, float rereturned, float charged,
			float delivered, float preturn, float sentre, float sentde, String refUsed, float capPartialCharge,
			float densPartialCharge, float densFullCharge) {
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
		this.capPartialCharge = capPartialCharge;
		this.densPartialCharge = densPartialCharge;
		this.densFullCharge = densFullCharge;
	}

	public String search(String searchTableName, String searchValue, int searchColumn) {
		String searchResult = "";

		List<List<String>> tableData = ob.getTableData(searchTableName);
		for (int i = 0; i < tableData.size(); i++) {
			if ((tableData.get(i).get(0).strip()).equals(searchValue)) {
				searchResult = tableData.get(i).get(searchColumn);
			}
		}
		if (searchResult.equals("")) {
			System.out.println("Search Failed for table: " + searchTableName + " with value: " + searchValue
					+ " in column: " + searchColumn);
		}
		return searchResult;
	}

	public double refCharged() {
		return (capPartialCharge * densPartialCharge) / densFullCharge;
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
