package hydraulic;

/**
 * Hydraulics system builder providing a fluent API
 */
public class HBuilder {
    private static final int MAX_EL = 10;

    private HSystem hs;
    private Element[] elem=new Element[MAX_EL];
    private int nextNumElem;
    private Element prec;
    private Element prec_vet[]=new Element[MAX_EL];
    private boolean isSp = false;
    private int used_exit[] = new int[MAX_EL];
    // numero dello split
    private int n_split=-1;

    public HBuilder() {
        this.hs = new HSystem();
    }
    
    private void recordPrec(Element e){
        prec_vet[n_split]=e;
    }

    private void add(Element e){
        hs.addElement(e);
        elem[nextNumElem++]=e;
        if(isSp){
            prec_vet[n_split].connect(e,used_exit[n_split]);
            isSp=false;
        }else{
            prec.connect(e);
        }
        prec=e;
    }


    /**
     * Add a source element with the given name
     * 
     * @param name name of the source element to be added
     * @return the builder itself for chaining 
     */
    public HBuilder addSource(String name) {
        Source s = new Source(name);
        hs.addElement(s);
        elem[nextNumElem++]=s;
        prec=s;
        isSp = false;
        return this;
    }

    /**
     * returns the hydraulic system built with the previous operations
     * 
     * @return the hydraulic system
     */
    public HSystem complete() {
        return hs;
    }

    /**
     * creates a new tap and links it to the previous element
     * 
     * @param name name of the tap
     * @return the builder itself for chaining 
     */
    public HBuilder linkToTap(String name) {
        Tap r = new Tap(name);
        add(r);
        return this;
    }

    /**
     * creates a sink and link it to the previous element
     * @param name name of the sink
     * @return the builder itself for chaining 
     */
    public HBuilder linkToSink(String name) {
        Sink k = new Sink(name);
        add(k);
        return this;
    }

    /**
     * creates a split and links it to the previous element
     * @param name of the split
     * @return the builder itself for chaining 
     */
    public HBuilder linkToSplit(String name) {
        Split t = new Split(name,2);
        add(t);
        return this;
    }

    /**
     * creates a multisplit and links it to the previous element
     * @param name name of the multisplit
     * @param numOutput the number of output of the multisplit
     * @return the builder itself for chaining 
     */
    public HBuilder linkToMultisplit(String name, int numOutput) {
        Multisplit m = new Multisplit(name, numOutput);
        add(m);
        return this;
    }

    /**
     * introduces the elements connected to the first output 
     * of the latest split/multisplit.
     * The element connected to the following outputs are 
     * introduced by {@link #then()}.
     *  
     * @return the builder itself for chaining 
     */
    public HBuilder withOutputs() {
        isSp=true;
        n_split++;
        recordPrec(elem[nextNumElem-1]);
        
        return this;     
    }

    /**
     * inform the builder that the next element will be
     * linked to the successive output of the previous split or multisplit.
     * The element connected to the first output is
     * introduced by {@link #withOutputs()}.
     * 
     * @return the builder itself for chaining 
     */
    public HBuilder then() {
        used_exit[n_split]++;
        isSp=true;
        return this;
    }

    /**
     * completes the definition of elements connected
     * to outputs of a split/multisplit. 
     * 
     * @return the builder itself for chaining 
     */
    public HBuilder done() {
        isSp=false;
        used_exit[n_split]=0;
        n_split--;
        return this;
    }

    /**
     * define the flow of the previous source
     * 
     * @param flow flow used in the simulation
     * @return the builder itself for chaining 
     */
    public HBuilder withFlow(double flow) {
        if(prec instanceof Source s){
            s.setFlow(flow);
        }
        return this;
    }

    /**
     * define the status of a tap as open,
     * it will be used in the simulation
     * 
     * @return the builder itself for chaining 
     */
    public HBuilder open() {
        if(prec instanceof Tap t){
            t.setOpen(true);
        }
        return this;
    }

    /**
     * define the status of a tap as closed,
     * it will be used in the simulation
     * 
     * @return the builder itself for chaining 
     */
    public HBuilder closed() {
        if(prec instanceof Tap t){
            t.setOpen(false);
        }
        return this;
    }

    /**
     * define the proportions of input flow distributed
     * to each output of the preceding a multisplit
     * 
     * @param props the proportions
     * @return the builder itself for chaining 
     */
    public HBuilder withPropotions(double[] props) {
        if(prec instanceof Multisplit m){
            m.setProportions(props);
        }
        return this;
    }

    /**
     * define the maximum flow theshold for the previous element
     * 
     * @param max flow threshold
     * @return the builder itself for chaining 
     */
    public HBuilder maxFlow(double max) {
        prec.setMaxFlow(max);
        return this;
    }
}
