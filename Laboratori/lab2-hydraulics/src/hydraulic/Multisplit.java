package hydraulic;

/**
 * Represents a multisplit element, an extension of the Split that allows many outputs
 * 
 * During the simulation each downstream element will
 * receive a stream that is determined by the proportions.
 */

public class Multisplit extends Split {
	private double [] prop;
	/**
	 * Constructor
	 * @param name the name of the multi-split element
	 * @param numOutput the number of outputs
	 */
	public Multisplit(String name, int numOutput) {
		super(name, numOutput);
	}
	
	
	/**
	 * Define the proportion of the output flows w.r.t. the input flow.
	 * 
	 * The sum of the proportions should be 1.0 and 
	 * the number of proportions should be equals to the number of outputs.
	 * Otherwise a check would detect an error.
	 * 
	 * @param proportions the proportions of flow for each output
	 */
	public void setProportions(double... proportions){
		prop = proportions;
	}

	public void simulate(SimulationObserver ob, double flow_in, boolean enableMaxFlowCheck){
		if(enableMaxFlowCheck && flow_in > getMaxFlow()){
			ob.notifyFlowError("Multisplit", getName(), flow_in, getMaxFlow());
		}
		double vet_flow []= new double[prop.length];
		for(int i =0; i < prop.length; i++){
			vet_flow[i] = prop[i]*flow_in;
		}
		ob.notifyFlow("Multisplit", getName(), flow_in, vet_flow);
		int i=0;
		for (Element e : uscite) {
			e.simulate(ob, vet_flow[i], enableMaxFlowCheck);
			i++;
		}
	}
}
