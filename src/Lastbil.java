public class Lastbil extends Fordon{
    public String varor;
    public String destination;

    public Lastbil(String märke, String regnr, String varor, String destination, int vikt) {
        super(märke, regnr, vikt);
        this.varor = varor;
        this.destination = destination;
    }
}
