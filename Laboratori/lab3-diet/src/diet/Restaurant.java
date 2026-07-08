package diet;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import diet.Order.OrderStatus;

/**
 * Represents a restaurant class with given opening times and a set of menus.
 */
public class Restaurant{
	private String name;
	private Map<String, Menu> mapMenu = new HashMap<>();

	private ArrayList<Time[]> orari= new ArrayList<>();
	private ArrayList<Order> ordini = new ArrayList<>();
	/**
	 * retrieves the name of the restaurant.
	 *
	 * @return name of the restaurant
	 */
	public String getName() {
		return name;
	}

	/**
	 * Define opening times.
	 * Accepts an array of strings (even number of elements) in the format {@code "HH:MM"},
	 * so that the closing hours follow the opening hours
	 * (e.g., for a restaurant opened from 8:15 until 14:00 and from 19:00 until 00:00,
	 * arguments would be {@code "08:15", "14:00", "19:00", "00:00"}).
	 *
	 * @param hm sequence of opening and closing times
	 */
	public void setHours(String ... hm) {
		for(int i=0; i<hm.length-1;i++){
			Time vet[] = {new Time(hm[i]), new Time(hm[++i])};
			orari.add(vet);
		}
	}

	/**
	 * Checks whether the restaurant is open at the given time.
	 *
	 * @param time time to check
	 * @return {@code true} is the restaurant is open at that time
	 */
	public boolean isOpenAt(String time){
		Time t = new Time(time);
		for (Time[] times : orari) {
			if(t.compareTo(times[0])>=0 && t.compareTo(times[1])<0)
				return true;
		}
		return false;
	}

	public Time nextOpen(Time time){
		int i=0;
		while(orari.get(i)[1].compareTo(time)<0){
			i++;
		}
		Time t = i>orari.size()?orari.get(0)[0]:orari.get(i)[0]; 
		return t;
	}

	/**
	 * Adds a menu to the list of menus offered by the restaurant
	 *
	 * @param menu	the menu
	 */
	public void addMenu(Menu menu) {
		mapMenu.put(menu.getName(), menu);
	}

	/**
	 * Gets the restaurant menu with the given name
	 *
	 * @param name	name of the required menu
	 * @return menu with the given name
	 */
	public Menu getMenu(String name) {
		return mapMenu.get(name);
	}

	public void addOrdine(Order o){
		ordini.add(o);
	}
	/**
	 * Retrieve all order with a given status with all the relative details in text format.
	 *
	 * @param status the status to be matched
	 * @return textual representation of orders
	 */
	public String ordersWithStatus(OrderStatus status) {
		ordini.sort(Comparator.comparing((Order o)-> o.getRistorante().getName()).thenComparing(Order::getCliente).thenComparing(Order::getOraConsegna));

		StringBuilder sb = new StringBuilder();
		for (Order o : ordini) {
			if(o.getStatus() == status){
				sb.append(o.toString());
			}
		}

		return sb.toString();
	}

	public Restaurant(String name) {
		this.name = name;
	}

	
}
