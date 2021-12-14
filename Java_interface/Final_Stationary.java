import java.util.Scanner;

public class Final_Stationary {

public static void main(String[] args) throws NumberFormatException, Exception {
	int facilityid,amountOfFuel,year;
	double co2,ch4,n2o;
	String customEmissionFactors,fuel,units;
	Scanner sc=new Scanner(System.in);
	Scanner sc1=new Scanner(System.in);
	Scanner sc2=new Scanner(System.in);
	System.out.println("Facility ID:");
	facilityid=sc.nextInt();
	System.out.println("Year:");
	year=sc.nextInt();
	System.out.println("Custom Emission Factors:");
	customEmissionFactors=sc1.next();
	System.out.println("fuel:");
	fuel=sc2.nextLine();
	System.out.println("Amount of fuel:");
	amountOfFuel=sc.nextInt();
	System.out.println("Units:");
	units=sc1.next();
	stationaryCombustion sb=new stationaryCombustion(facilityid,year,customEmissionFactors,fuel,amountOfFuel, units);
	co2=sb.co2Factor();
	System.out.println("CO2 "+co2);
	ch4=sb.ch4Factor();
	System.out.println("CH4 "+ch4);
	n2o=sb.n2oFactor();
	System.out.println("N2O "+n2o);
	Scanner sc3=new Scanner(System.in);
	String parameter=sc2.nextLine();
	System.out.println("CO2E "+sb.Co2eFactor(parameter,co2,ch4,n2o));
	System.out.println("BioCo2 "+sb.bioCo2Factor());
	System.out.println("EF "+sb.efFactor(parameter));



}

}
