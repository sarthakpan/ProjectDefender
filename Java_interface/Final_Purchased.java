import java.util.Scanner;

public class Final_Purchased {
	public static void main(String[] args) throws NumberFormatException, Exception {
		int facilityId,amountOfElectricityConsumption,year;
		double co2,ch4,n2o,co2e,ef;
		String  units,CalculationApproach,TypeOfEmissionFactor,CustomEmissionFactor;
		Scanner sc=new Scanner(System.in);
		Scanner sc1=new Scanner(System.in);
		Scanner sc2=new Scanner(System.in);
		System.out.println("Year:");
		year=sc.nextInt();
		System.out.println("Facility ID:");
		facilityId=sc.nextInt();
		System.out.println("Amount Of Electricity Consumption");
		amountOfElectricityConsumption=sc.nextInt();
		System.out.println("Units:");
		units=sc1.next();
		System.out.println("Calculation Approach");
		CalculationApproach=sc2.nextLine();
		System.out.println("Type Of Emission Factor:");
		TypeOfEmissionFactor=sc2.nextLine();
		System.out.println("Custom Emission Factor:");
		CustomEmissionFactor=sc2.nextLine();
		Purchased pe=new Purchased(year,facilityId,amountOfElectricityConsumption,units,CalculationApproach,TypeOfEmissionFactor,CustomEmissionFactor);
		co2=pe.co2Factor();
		System.out.println("CO2: "+co2);
		ch4=pe.ch4Factor();
		System.out.println("CH4: "+ch4);
		n2o=pe.n2oFactor();
		System.out.println("N2O: "+n2o);
		System.out.println("Enter GWP dataset (IPCC assessment): ");
		String parameter=sc2.nextLine();
		co2e=pe.Co2eFactor(parameter,co2, ch4, n2o);
		System.out.println("CO2e: "+co2e);
		ef=pe.purchased_EF(parameter);
		System.out.println("EF: "+ef);
		
	}
		
}
