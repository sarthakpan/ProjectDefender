package first.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

@Document(collection = "Dropdowns")
public class Dropdown {
	@JsonSerialize(using = ToStringSerializer.class)

	@Id
	private String id;

	@Field("location")
	private List<Location> location;
	@Field("scope")
	private List<Scope> scope;
	@Field("fuelSource")
	private List<FuelSource> fuelSource;
	@Field("purchasedEnergy")
	private List<PurchasedEnergy> purchasedEnergy;
	@Field("energyUnits")
	private List<String> energyUnits;
	@Field("fuelConsumptionUnits")
	private List<String> fuelConsumptionUnits;
	@Field("s3Units")
	private List<String> s3Units;
	@Field("customNumeratorUnit")
	private List<String> customNumeratorUnit;
	@Field("stationaryCombustionType")
	private List<String> stationaryCombustionType;
	@Field("s1ActivityType")
	private List<S1ActivityType> s1ActivityType;
	@Field("s3Category")
	private List<String> s3Category;
	@Field("s3Dataset")
	private List<String> s3Dataset;
	@Field("transportType")
	private List<String> transportType;
	@Field("s3ActivityType")
	private List<String> s3ActivityType;
	@Field("refCommonName")
	private List<String> refCommonName;
	@Field("s3VehicleType")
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

	class S3VehicleType {
		@Field("name")
		private String name;
		@Field("type")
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

	class S1ActivityType {
		@Field("name")
		private String name;
		@Field("units")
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

	class Location {
		@Field("country")
		private String country;
		@Field("city")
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

	class Scope {
		@Field("scopeType")
		private String scopeType;
		@Field("scopeCategory")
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

	class FuelSource {
		@Field("fuelType")
		private String fuelType;
		@Field("fuelCategory")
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

	class PurchasedEnergy {
		@Field("purchasedEnergyType")
		private String purchasedEnergyType;
		@Field("purchasedEnergyCategory")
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
