package hydraulic;

/**
 * Represents a split element, a.k.a. T element
 * 
 * During the simulation each downstream element will
 * receive a stream that is half the input stream of the split.
 */

public class Split extends Element {
	

	/**
	 * Constructor
	 * @param name name of the split element
	 */
	public Split(String name) {
		super(name, 2);
	}
	protected Split(String name, int size) {
		super(name, size);
	}

	public boolean checkExt(){
		int i=0;
		for (Element e : uscite) {
			if(e != null) i++;
			if(i>1) return false;
		}
		return true;
	}


	public void popIng(HSystem hs, String name) {
		for(int i = 0; i<uscite.length; i++){
			
			if(uscite[i]!=null && uscite[i].getName().equals(name)){
				uscite[i]=null;
				hs.setNumElem(hs.getNumElem()-1);
				return;
			}
		}
	}
	@Override
	public void simulate(SimulationObserver observer, double flow, boolean flag) {
		if(flag && flow > getMaxFlow()){
			observer.notifyFlowError("Split", getName(), flow, getMaxFlow());
		}
		observer.notifyFlow("Split", getName(), flow, flow/2, flow/2);

		uscite[0].simulate(observer, flow/2, flag);
		uscite[1].simulate(observer, flow/2, flag);
	}

}
