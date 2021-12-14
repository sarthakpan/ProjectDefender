import java.util.Scanner;

public class Final_Refrigerants {

	public static void main(String[] args) throws NumberFormatException, Exception {
		// TODO Auto-generated method stub
			int facilityid,year;
			String RefrigerationEquipment,refrigerantUsed,n1;
			float inventoryAtBeginning,inventoryAtEnd,refrigerantPurchased,refrigerantReturned,refrigerantRereturned,
			refrigerantCharged,refrigerantDelivered,producerReturn,refrigerantSentRecycle,
			refrigerantSentDestruction,capacity,partialPressure,fullPressure;
			Scanner sc=new Scanner(System.in);
			Scanner sc1=new Scanner(System.in);
			System.out.println("Year:");
			year=sc.nextInt();
			System.out.println("Facility ID");
			facilityid=sc.nextInt();
			System.out.println("Type of Air Conditioning and Refrigeration Equipment");
			RefrigerationEquipment=sc.next();
			System.out.println("Refrigerant Used");
			refrigerantUsed=sc1.nextLine();
			System.out.println("Refrigerant inventory (in storage, not equipment) at the beginning of the year");
			inventoryAtBeginning=sc.nextFloat();
			System.out.println("Refrigerant inventory (in storage, not equipment) at the end of the year");
			inventoryAtEnd=sc.nextFloat();
			System.out.println("Refrigerant purchased from producers/ distributors");
			refrigerantPurchased=sc.nextFloat();
			System.out.println("Refrigerant returned by equipment users");
			refrigerantReturned=sc.nextFloat();
			System.out.println("Refrigerant returned after off-site recycling or reclamation");
			refrigerantRereturned=sc.nextFloat();
			System.out.println("Refrigerant charged into equipment*If not known, see steps A1 to A4 for a default value");
			refrigerantCharged=sc.nextFloat();
			System.out.println("Refrigerant delivered to equipment users in containers");
			refrigerantDelivered=sc.nextFloat();
			System.out.println("Refrigerant returned to refrigerant producers");
			producerReturn=sc.nextFloat();
			System.out.println("Refrigerant sent off-site for recycling or reclamation");
			refrigerantSentRecycle=sc.nextFloat();
			System.out.println("Refrigerant sent off-site for destruction");
			refrigerantSentDestruction=sc.nextFloat();
			Refrigerants t=new Refrigerants(inventoryAtBeginning,inventoryAtEnd,refrigerantPurchased,refrigerantReturned,refrigerantRereturned,refrigerantCharged,refrigerantDelivered,producerReturn,refrigerantSentRecycle,refrigerantSentDestruction,refrigerantUsed);
			System.out.println("CO2-Equivalent Emissions (tonnes): "+t.factorCalculate());
			System.out.println("Nameplate Capacity of Partially Charged Equipment");
			capacity=sc.nextFloat();
			System.out.println("Density or Pressure** of partical charge");
			partialPressure=sc.nextFloat();
			System.out.println("Density or Pressure** of full charge");
			fullPressure=sc.nextFloat();
			System.out.println("Refrigerant charged into equipment Z = WX/Y: "+(capacity*partialPressure)/fullPressure);			
		}

}
