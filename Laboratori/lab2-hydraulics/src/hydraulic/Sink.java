package hydraulic;

import static hydraulic.SimulationObserver.NO_FLOW;

/**
 * Represents the sink, i.e. the terminal element of a system
 *
 */
public class Sink extends Element {
	/**
	 * Constructor
	 * @param name name of the sink element
	 */
	public Sink(String name) {
			super(name);
	}

	public void connect(Element el){}

	@Override
	public Element getOutput(){
		return null;
	}

	@Override
	public void simulate(SimulationObserver observer, double flow_in, boolean flag) {
		if(flag && flow_in > getMaxFlow()){
			observer.notifyFlowError("Split", getName(), flow_in, getMaxFlow());
		}
		observer.notifyFlow("Sink", getName(), flow_in, NO_FLOW);
	}
}
