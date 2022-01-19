package first.formule;

import java.util.List;

import first.controller.BaseController;

public class RefrigerantsFormule {
	float inventoryAtBeginning, inventoryAtEnd, refrigerantPurchased, refrigerantReturned, refrigerantRereturned,
			refrigerantCharged, refrigerantDelivered, producerReturn, refrigerantSentRecycle,
			refrigerantSentDestruction, capPartialCharge, densPartialCharge, densFullCharge;
	String refrigerantUsed, companyId;
	BaseController ob = new BaseController();

	public RefrigerantsFormule(float rIb, float rIe, float amount, float returned, float rereturned, float charged,
			float delivered, float preturn, float sentre, float sentde, String refUsed, float capPartialCharge,
			float densPartialCharge, float densFullCharge, String companyId) {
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
		this.companyId = companyId;
	}

	public String search(String searchTableName, String searchValue, int searchColumn) {
		String searchResult = "";
		int flag = 0;

		List<List<String>> tableData = ob.getTableData(searchTableName, companyId);
		for (int i = 0; i < tableData.size(); i++) {
			if (searchValue.compareTo(tableData.get(i).get(0)) == 0) {// (tableData.get(i).get(0).strip()).equals(searchValue)
				searchResult = tableData.get(i).get(searchColumn);
				flag = 1;
				break;
			}
		}
		if (flag == 0) {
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
		AG = Float.parseFloat(search("Refrigerants", refrigerantUsed, 5).replaceAll(",", ""));
		k = P * AF * AG;
		return k;
	}

}
