package mountainhuts;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Class {@code Region} represents the main facade
 * class for the mountains hut system.
 * 
 * It allows defining and retrieving information about
 * municipalities and mountain huts.
 *
 */
public class Region {
	private final String name;
	private List<AltitudineRanges> ranges;
	private Map<String, Municipality> comuni;
	private Map<String, MountainHut> rifugi;
	/**
	 * Create a region with the given name.
	 * 
	 * @param name
	 *            the name of the region
	 */
	public Region(String name) {
		this.name = name;
		ranges = new ArrayList<>();
		comuni = new HashMap<>();
		rifugi = new HashMap<>();
	}

	/**
	 * Return the name of the region.
	 * 
	 * @return the name of the region
	 */
	public String getName() {
		return this.name;
	}

	/**
	 * Create the ranges given their textual representation in the format
	 * "[minValue]-[maxValue]".
	 * 
	 * @param ranges
	 *            an array of textual ranges
	 */
	public void setAltitudeRanges(String... ranges) {
		for (String range : ranges) {
				AltitudineRanges a = new AltitudineRanges(range);
				this.ranges.add(a);
		}
	}

	/**
	 * Return the textual representation in the format "[minValue]-[maxValue]" of
	 * the range including the given altitude or return the default range "0-INF".
	 * 
	 * @param altitude
	 *            the geographical altitude
	 * @return a string representing the range
	 */
	public String getAltitudeRange(Integer altitude) {
		Optional<String> o = ranges.stream()
			.filter(e -> (e.getMaxAlt() >= altitude && e.getMinAlt() <= altitude))
			.map(r->r.toString())
			.findFirst();
		return o.orElse(AltitudineRanges.DEFAULT.toString());
	}

	private String getAltitudeRange(MountainHut m){
		return getAltitudeRange(m.getAltitude().orElseGet(()->m.getMunicipality().getAltitude()));
	}

	/**
	 * Return all the municipalities available.
	 * 
	 * The returned collection is unmodifiable
	 * 
	 * @return a collection of municipalities
	 */
	public Collection<Municipality> getMunicipalities() {
		return Collections.unmodifiableCollection(comuni.values());
	}

	/**
	 * Return all the mountain huts available.
	 * 
	 * The returned collection is unmodifiable
	 * 
	 * @return a collection of mountain huts
	 */
	public Collection<MountainHut> getMountainHuts() {
		return Collections.unmodifiableCollection(rifugi.values());
	}

	/**
	 * Create a new municipality if it is not already available or find it.
	 * Duplicates must be detected by comparing the municipality names.
	 * 
	 * @param name
	 *            the municipality name
	 * @param province
	 *            the municipality province
	 * @param altitude
	 *            the municipality altitude
	 * @return the municipality
	 */
	public Municipality createOrGetMunicipality(String name, String province, Integer altitude) {
		return comuni.computeIfAbsent(name, (m)-> new Municipality(name, province, altitude));
	}

	/**
	 * Create a new mountain hut if it is not already available or find it.
	 * Duplicates must be detected by comparing the mountain hut names.
	 *
	 * @param name
	 *            the mountain hut name
	 * @param category
	 *            the mountain hut category
	 * @param bedsNumber
	 *            the number of beds in the mountain hut
	 * @param municipality
	 *            the municipality in which the mountain hut is located
	 * @return the mountain hut
	 */
	public MountainHut createOrGetMountainHut(String name, String category, 
											  Integer bedsNumber, Municipality municipality) {
		return rifugi.computeIfAbsent(name, (m)-> new MountainHut(name, category, bedsNumber, municipality));
	}

	/**
	 * Create a new mountain hut if it is not already available or find it.
	 * Duplicates must be detected by comparing the mountain hut names.
	 * 
	 * @param name
	 *            the mountain hut name
	 * @param altitude
	 *            the mountain hut altitude
	 * @param category
	 *            the mountain hut category
	 * @param bedsNumber
	 *            the number of beds in the mountain hut
	 * @param municipality
	 *            the municipality in which the mountain hut is located
	 * @return a mountain hut
	 */
	public MountainHut createOrGetMountainHut(String name, Integer altitude, String category, 
											  Integer bedsNumber, Municipality municipality) {
		return rifugi.computeIfAbsent(name, (m)-> new MountainHut(name, altitude, category, bedsNumber, municipality));
	}

	/**
	 * Creates a new region and loads its data from a file.
	 * 
	 * The file must be a CSV file and it must contain the following fields:
	 * <ul>
	 * <li>{@code "Province"},
	 * <li>{@code "Municipality"},
	 * <li>{@code "MunicipalityAltitude"},
	 * <li>{@code "Name"},
	 * <li>{@code "Altitude"},
	 * <li>{@code "Category"},
	 * <li>{@code "BedsNumber"}
	 * </ul>
	 * 
	 * The fields are separated by a semicolon (';'). The field {@code "Altitude"}
	 * may be empty.
	 * 
	 * @param name
	 *            the name of the region
	 * @param file
	 *            the path of the file
	 */
	public static Region fromFile(String name, String file) {
		Objects.requireNonNull(name);
		Objects.requireNonNull(file);

		Region r = new Region(name);


		List<String> l = readData(file);

		List<MountainHut> lista = l.stream()
			.skip(1)
			.map(s->{
				String vet[] = s.split(";");
				Municipality m = r.createOrGetMunicipality(vet[1], vet[0], Integer.valueOf(vet[2]));


				return r.createOrGetMountainHut(vet[3],  vet[4].isEmpty()?null:Integer.valueOf(vet[4]), vet[5], Integer.valueOf(vet[6]), m);
			})
			.collect(Collectors.toList());

		lista.forEach(rif->{
			if(rif.getAltitude().isPresent())
				r.createOrGetMountainHut(rif.getName(),rif.getAltitude().orElse(null) , rif.getCategory(), rif.getBedsNumber(),rif.getMunicipality());
			});

		return r;
	}

	/**
	 * Reads the lines of a text file.
	 *
	 * @param file path of the file
	 * @return a list with one element per line
	 */
	public static List<String> readData(String file) {
		try (BufferedReader in = new BufferedReader(new FileReader(file))) {
			return in.lines().toList();
		} catch (IOException e) {
			System.err.println(e.getMessage());
			return new ArrayList<>();
		}
	}

	/**
	 * Count the number of municipalities with at least a mountain hut per each
	 * province.
	 * 
	 * @return a map with the province as key and the number of municipalities as
	 *         value
	 */
	public Map<String, Long> countMunicipalitiesPerProvince() {
		Map<String, Long> mappa = getMountainHuts().stream()
			.map(MountainHut::getMunicipality)
			.distinct() // devo contare solo una volta i comuni che hanno più mountainhut
			.collect(Collectors.groupingBy(
				Municipality::getProvince,
				Collectors.counting()
			));
		return mappa;
	}

	/**
	 * Count the number of mountain huts per each municipality within each province.
	 * 
	 * @return a map with the province as key and, as value, a map with the
	 *         municipality as key and the number of mountain huts as value
	 */
	public Map<String, Map<String, Long>> countMountainHutsPerMunicipalityPerProvince() {
		Map<String, Map<String, Long>> mappa = getMountainHuts().stream()
			.collect(Collectors.groupingBy(
				m->m.getMunicipality().getProvince(),  // raggruppo per provincia e creo una mappa
				HashMap::new,
				Collectors.groupingBy( //il valore della mappa è un'altra mappa con chiave il nome del paese e come valore il numero di occorrenze per quel paese
					m->m.getMunicipality().getName(),
					HashMap::new,
					Collectors.counting()
			)
			));
		return mappa;
	}

	/**
	 * Count the number of mountain huts per altitude range. If the altitude of the
	 * mountain hut is not available, use the altitude of its municipality.
	 * 
	 * @return a map with the altitude range as key and the number of mountain huts
	 *         as value
	 */
	public Map<String, Long> countMountainHutsPerAltitudeRange() {
		Map<String, Long> mappa = getMountainHuts().stream()
			.collect(Collectors.groupingBy(
				this::getAltitudeRange, //m->getAltitudeRange(m)
				Collectors.counting()
			));

		//la mappa ha per ora solo il numero di mh in range con un conto >0, memorizziamo anche quelli =0
		ranges.stream()
			.map(AltitudineRanges::toString)
			.forEach(s->{
				mappa.putIfAbsent(s, Long.valueOf(0));
			});
		return mappa;
	}

	/**
	 * Compute the total number of beds available in the mountain huts per each
	 * province.
	 * 
	 * @return a map with the province as key and the total number of beds as value
	 */
	public Map<String, Integer> totalBedsNumberPerProvince() {
		Map<String, Integer> mappa = getMountainHuts().stream()
			.collect(Collectors.groupingBy(
				m->m.getMunicipality().getProvince(),
				Collectors.summingInt(m->m.getBedsNumber())
			));
		return mappa;
	}

	/**
	 * Compute the maximum number of beds available in a single mountain hut per
	 * altitude range. If the altitude of the mountain hut is not available, use the
	 * altitude of its municipality.
	 * 
	 * @return a map with the altitude range as key and the maximum number of beds
	 *         as value
	 */
	public Map<String, Optional<Integer>> maximumBedsNumberPerAltitudeRange() { // raggruppo per altitudine (chiave) di ogni MountainHut. Ogni valore (Mountainhut) rispettivo alla relativa chiave lo sovrascrivo con il numero dei suoi letti e poi considero solo il massimo  
		Map<String, Optional<Integer>> mappa = getMountainHuts().stream()
			.collect(Collectors.groupingBy(
				this::getAltitudeRange, // m->getAltitudeRange(m), chiave della mappa e del raggruppamento
				Collectors.mapping(
					MountainHut::getBedsNumber, //sostituisce i valori senza cambiare il raggruppamento precedente
					Collectors.maxBy(Comparator.naturalOrder()) 
				)
			));

			//aggiungiamo alla mappa i range senza mountainhut
			ranges.stream()
				.map(AltitudineRanges::toString)
				.forEach(s->{
					mappa.putIfAbsent(s, Optional.of(0));
				});
		return mappa;
	}

	/**
	 * Compute the municipality names per number of mountain huts in a municipality.
	 * The lists of municipality names must be in alphabetical order.
	 * 
	 * @return a map with the number of mountain huts in a municipality as key and a
	 *         list of municipality names as value
	 */
	public Map<Long, List<String>> municipalityNamesPerCountOfMountainHuts() {
		Map<Long, List<String>> mappa = getMountainHuts().stream()
			.collect(Collectors.collectingAndThen(
				Collectors.groupingBy(
					(MountainHut m)-> m.getMunicipality().getName(),
					TreeMap::new,
					Collectors.counting()
				),
				me -> me.entrySet().stream()
					.collect(Collectors.groupingBy(
						Map.Entry::getValue, // raggruppo le coppie (chiave, valore) per il valore. ((valore)->(chiave, valore); ...)
						Collectors.mapping(
							Map.Entry::getKey, // senza cambiare il raggruppamento precedente sostituisco le coppie con solo la loro chiave ((valore)->(chiave); ...)
							Collectors.toList()) // aggiungo ad una lista tutte le vecchie chiavi che sono state raggruppate perchè associate inizialmente allo stesso valore ((valore)->(chiave1, chiave2, chiave3); ...)
					))
			)		
		);
			
		return mappa;
	}

	@Override
	public String toString() {
		return "Region [name=" + name + ", ranges=" + ranges + ", comuni=" + comuni + ", rifugi=" + rifugi + "]";
	}


	
}
