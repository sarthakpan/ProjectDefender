import java.util.Scanner;

public class Final_transport {

	public static void main(String[] args) throws NumberFormatException, Exception {
		int year,amountOfActivityType;
		double converted,res;
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		Scanner sc2=new Scanner(System.in);
		String category,emissionFactorDataset,modeOfTransport,activityType,vehicleType,units;
		System.out.println("Year:");
		year=sc.nextInt();
		System.out.println("Category:");
		category=sc1.nextLine();
		System.out.println("Emission Factor Data Set:");
		emissionFactorDataset=sc1.nextLine();
		System.out.println("Mode of Transport:");
		modeOfTransport=sc1.nextLine();
		System.out.println("Activity Type:");
		activityType=sc1.nextLine();
		System.out.println("Vehicle Type:");
		vehicleType=sc1.nextLine();
		System.out.println("Amount of Activity Type:");
		amountOfActivityType=sc.nextInt();
		System.out.println("Units of Measurement:");
		units=sc1.nextLine();
		transportation t=new transportation(year,amountOfActivityType,category,emissionFactorDataset,modeOfTransport,activityType,vehicleType,units);
		double co2=t.co2Factor();
		System.out.println("Transport emission co2 : "+co2);
		double ch4=t.ch4Factor();
		System.out.println("Transport emission ch4 : "+ch4);
		double n2o=t.n2oFactor();
		System.out.println("Transport emission n2o : "+n2o);
		System.out.println("Enter GWP dataset (IPCC assessment):");
		String data=sc2.nextLine();
		double co2e=t.Co2eFactor(data,co2,ch4,n2o);
		System.out.println("Transport emission co2e : "+co2e);
		double bioco2=t.bioCo2Factor();
		System.out.println("Transport emission bioco2 : "+bioco2);
		double EF=t.efFactor(data);
		System.out.println("Transport emission EF : "+EF);

	}

}
