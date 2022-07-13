package first.model;

import java.util.List;

import org.springframework.cloud.gcp.data.firestore.Document;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.google.cloud.firestore.annotation.DocumentId;
import com.google.cloud.firestore.annotation.PropertyName;

@Document(collectionName = "dropdowns")
public class Dropdown {
	@JsonSerialize(using = ToStringSerializer.class)

	@DocumentId
	private String id;
	@PropertyName("location")
	private List<Location> location;
	@PropertyName("scope")
	private List<Scope> scope;
	@PropertyName("fuelSource")
	private List<FuelSource> fuelSource;
	@PropertyName("purchasedEnergy")
	private List<PurchasedEnergy> purchasedEnergy;
	@PropertyName("energyUnits")
	private List<String> energyUnits;
	@PropertyName("fuelConsumptionUnits")
	private List<String> fuelConsumptionUnits;
	@PropertyName("s3Units")
	private List<String> s3Units;
	@PropertyName("customNumeratorUnit")
	private List<String> customNumeratorUnit;
	@PropertyName("stationaryCombustionType")
	private List<String> stationaryCombustionType;
	@PropertyName("s1ActivityType")
	private List<S1ActivityType> s1ActivityType;
	@PropertyName("s3Category")
	private List<String> s3Category;
	@PropertyName("s3Dataset")
	private List<String> s3Dataset;
	@PropertyName("transportType")
	private List<String> transportType;
	@PropertyName("s3ActivityType")
	private List<String> s3ActivityType;
	@PropertyName("refCommonName")
	private List<String> refCommonName;
	@PropertyName("s3VehicleType")
	private List<S3VehicleType> s3VehicleType;

	Dropdown() {
	}

	public List<String> getRefCommonName() {
		return refCommonName;
	}

	public void setRefCommonName(List<String> refCommonName) {
		this.refCommonName = refCommonName;
	}

	public String getId() {
		return id;
	}

	public List<Location> getLocation() {
		return location;
	}

	public List<Scope> getScope() {
		return scope;
	}

	public List<FuelSource> getFuelSource() {
		return fuelSource;
	}

	public List<PurchasedEnergy> getPurchasedEnergy() {
		return purchasedEnergy;
	}

	public List<String> getEnergyUnits() {
		return energyUnits;
	}

	public List<String> getFuelConsumptionUnits() {
		return fuelConsumptionUnits;
	}

	public List<String> getS3Units() {
		return s3Units;
	}

	public List<String> getCustomNumeratorUnit() {
		return customNumeratorUnit;
	}

	public List<String> getStationaryCombustionType() {
		return stationaryCombustionType;
	}

	public List<S1ActivityType> getS1ActivityType() {
		return s1ActivityType;
	}

	public List<String> getS3Category() {
		return s3Category;
	}

	public List<String> getS3Dataset() {
		return s3Dataset;
	}

	public List<String> getTransportType() {
		return transportType;
	}

	public List<String> getS3ActivityType() {
		return s3ActivityType;
	}

	public List<S3VehicleType> getS3VehicleType() {
		return s3VehicleType;
	}

	public static class S3VehicleType {
		@PropertyName("name")
		private String name;
		@PropertyName("type")
		private List<String> type;

		S3VehicleType() {
		}

		public String getName() {
			return name;
		}

		public List<String> getType() {
			return type;
		}

	}

	public static class S1ActivityType {
		@PropertyName("name")
		private String name;
		@PropertyName("units")
		private List<String> units;

		S1ActivityType() {
		}

		public String getName() {
			return name;
		}

		public List<String> getUnits() {
			return units;
		}

	}

	public static class Location {
		@PropertyName("country")
		private String country;
		@PropertyName("city")
		private List<String> city;

		Location() {
		}

		public String getCountry() {
			return country;
		}

		public List<String> getCity() {
			return city;
		}
	}

	public static class Scope {
		@PropertyName("scopeType")
		private String scopeType;
		@PropertyName("scopeCategory")
		private List<String> scopeCategory;

		Scope() {
		}

		public String getScopeType() {
			return scopeType;
		}

		public List<String> getScopeCategory() {
			return scopeCategory;
		}

	}

	public static class FuelSource {
		@PropertyName("fuelType")
		private String fuelType;
		@PropertyName("fuelCategory")
		private List<String> fuelCategory;

		FuelSource() {
		}

		public String getFuelType() {
			return fuelType;
		}

		public List<String> getFuelCategory() {
			return fuelCategory;
		}
	}

	public static class PurchasedEnergy {
		@PropertyName("purchasedEnergyType")
		private String purchasedEnergyType;
		@PropertyName("purchasedEnergyCategory")
		private List<String> purchasedEnergyCategory;

		PurchasedEnergy() {
		}

		public String getPurchasedEnergyType() {
			return purchasedEnergyType;
		}

		public List<String> getPurchasedEnergyCategory() {
			return purchasedEnergyCategory;
		}
	}
}
