import java.util.Scanner;

public class Final_mobile {

	public static void main(String[] args) throws Exception {
		int facilityid, activityamount, year;
		double co2, ch4, n2o;
		String activitytype, vehicletype, fuelsource, unitoffuel;
		Scanner sc = new Scanner(System.in);
		Scanner sc1 = new Scanner(System.in);
		Scanner sc2 = new Scanner(System.in);
		// System.out.println("Year:");
		// year=sc.nextInt();
		// System.out.println("Facility ID:");
		// facilityid=sc.nextInt();
		// System.out.println("Activity type:");
		// activitytype=sc1.nextLine();
		// System.out.println("Fuel Source:");
		// fuelsource=sc1.nextLine();
		// System.out.println("Vehicle Type:");
		// vehicletype=sc1.nextLine();
		// System.out.println("Activity Amount:");
		// activityamount=sc1.nextInt();
		// System.out.println("Unit of Fuel amount:");
		// unitoffuel=sc2.nextLine();
		year = 2018;
		facilityid = 1;
		activitytype = "Distance Activity";// "Custom emission factor";
		fuelsource = "Motor Gasoline";// "Example S1 - Mobile";
		vehicletype = "Gasoline Passenger Cars";
		activityamount = 100;
		unitoffuel = "km";
		mobileCombustion m = new mobileCombustion(year, facilityid, activitytype, fuelsource, vehicletype,
				activityamount, unitoffuel);
		co2 = m.co2Factor();
		System.out.println("CO2 " + co2);
		ch4 = m.ch4Factor();
		System.out.println("CH4 " + ch4);
		n2o = m.n2oFactor();
		System.out.println("NO2 " + n2o);
		Scanner sc3 = new Scanner(System.in);
		// String dataset=sc3.nextLine();
		String dataset = "2014 IPCC Fifth Assessment";
		System.out.println("EF " + m.efFactor(dataset));
		System.out.println("CO2E " + m.Co2eFactor(dataset, co2, ch4, n2o));
		System.out.println("BioCO2 " + m.bioCo2Factor());

	}

}
