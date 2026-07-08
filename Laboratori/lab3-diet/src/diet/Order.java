package diet;

import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 * Represents and order issued by an {@link Customer} for a {@link Restaurant}.
 *
 * When an order is printed to a string is should look like:
 * <pre>
 *  RESTAURANT_NAME, USER_FIRST_NAME USER_LAST_NAME : DELIVERY(HH:MM):
 *  	MENU_NAME_1->MENU_QUANTITY_1
 *  	...
 *  	MENU_NAME_k->MENU_QUANTITY_k
 * </pre>
 */
public class Order {
	private Customer cliente;
	private Restaurant ristorante;

	private Time oraConsegna;



	private OrderStatus statoOrdine = OrderStatus.ORDERED;
	private PaymentMethod metodoPagamento = PaymentMethod.CASH;
	private SortedMap<Menu, Integer> mapMenu = new TreeMap<>(Comparator.comparing(Menu::getName));


	/**
	 * Possible order statuses
	 */
	public enum OrderStatus {
		ORDERED, READY, DELIVERED
	}

	/**
	 * Accepted payment methods
	 */
	public enum PaymentMethod {
		PAID, CASH, CARD
	}

	/**
	 * Set payment method
	 * @param pm the payment method
	 */
	public void setPaymentMethod(PaymentMethod pm) {
		metodoPagamento = pm;
	}

	/**
	 * Retrieves current payment method
	 * @return the current method
	 */
	public PaymentMethod getPaymentMethod() {
		return metodoPagamento;
	}

	/**
	 * Set the new status for the order
	 * @param os new status
	 */
	public void setStatus(OrderStatus os) {
		statoOrdine = os;
	}

	/**
	 * Retrieves the current status of the order
	 *
	 * @return current status
	 */
	public OrderStatus getStatus() {
		return statoOrdine;
	}

	public Restaurant getRistorante() {
		return ristorante;
	}
	public Customer getCliente() {
		return cliente;
	}	
	public Time getOraConsegna() {
		return oraConsegna;
	}

	/**
	 * Add a new menu to the order with a given quantity
	 *
	 * @param menu	menu to be added
	 * @param quantity quantity
	 * @return the order itself (allows method chaining)
	 */
	public Order addMenus(String menu, int quantity) {
		Menu m = ristorante.getMenu(menu);
		mapMenu.put(m, quantity);
		return this;
	}

	private void setOraConsegna(Time time){
		if(this.ristorante.isOpenAt(time.toString())){
			this.oraConsegna = time;
		}else{
			this.oraConsegna = this.ristorante.nextOpen(time);
		}
	}
	
	public Order(Customer cliente, Restaurant ristorante, Time oraConsegna) {
		this.cliente = cliente;
		this.ristorante = ristorante;
		setOraConsegna(oraConsegna);
	}
	
	
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(ristorante.getName() + ", " + cliente.toString() + " : ("+oraConsegna.toString()+"):\n");
		for (Map.Entry<Menu, Integer> e : mapMenu.entrySet()) {
			sb.append("\t" + e.getKey().getName()+ "->"+ e.getValue()+"\n");
		}
		return sb.toString();
	}
	
}
