package hydraulic;

/**
 * Represents a tap that can interrupt the flow.
 * 
 * The status of the tap is defined by the method
 * {@link #setOpen(boolean) setOpen()}.
 */

public class Tap extends Element {
	private boolean open;

	/**
	 * Constructor
	 * @param name name of the tap element
	 */
	public Tap(String name) {
		super(name);
	}

	/**
	 * Set whether the tap is open or not. The status is used during the simulation.
	 *
	 * @param open opening status of the tap
	 */
	public void setOpen(boolean open){
		this.open = open;
	}



	@Override
	public void simulate(SimulationObserver observer, double flow_in, boolean flag) {
		if(flag && flow_in > getMaxFlow()){
			observer.notifyFlowError("Split", getName(), flow_in, getMaxFlow());
		}
		observer.notifyFlow("Tap", getName(), flow_in, (open?flow_in:0.0));
		uscite[0].simulate(observer, (open?flow_in:0.0), flag);	

	}
		
}
