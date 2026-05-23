package mountainhuts;

import java.util.Optional;

/**
 * Represents a mountain hut
 * 
 * It includes a name, optional altitude, category,
 * number of beds and location municipality.
 *  
 *
 */
public class MountainHut {
	private final String name;
	private final Municipality municipality;
	private Optional<Integer> altitude;
	private String category;
	private Integer bedsNumber;

	public MountainHut(String name, String category, Integer bedsNumber, Municipality municipality) {
		this.name = name;
		this.municipality = municipality;
		this.category = category;
		this.bedsNumber = bedsNumber;
		altitude = Optional.empty();
	}
	
	public MountainHut(String name, Integer altitude, String category, Integer bedsNumber, Municipality municipality) {
		this.name = name;
		this.municipality = municipality;
		this.altitude = Optional.ofNullable(altitude);
		this.category = category;
		this.bedsNumber = bedsNumber;
	}

	public MountainHut(String completa){
		String vet[] = completa.split(";");
		this.municipality = new Municipality(vet[1], vet[0], Integer.valueOf(vet[2]));
		this.name = vet[3];
		this.altitude = Optional.ofNullable(Integer.valueOf(vet[4]));
		this.bedsNumber = Integer.valueOf(vet[5]);
	}


	/**
	 * Retrieves the name of the hut
	 * @return name of the hut
	 */
	public String getName() {
		return name;
	}

	/**
	 * Retrieves altituted if available
	 * 
	 * @return optional hut altitude
	 */
	public Optional<Integer> getAltitude() {
		return altitude;
	}

	/**
	 * Retrieves the category of the hut
	 * @return hut category
	 */
	public String getCategory() {
		return category;
	}

	/**
	 * Retrieves the number of beds available in the hut
	 * @return number of beds
	 */
	public Integer getBedsNumber() {
		return bedsNumber;
	}

	/**
	 * Retrieves the municipality of the hut
	 * @return hut municipality
	 */
	public Municipality getMunicipality() {
		return municipality;
	}

	@Override
	public String toString() {
		return name + "," + municipality + "," + altitude + ","
				+ category + "," + bedsNumber;
	}

	
}
