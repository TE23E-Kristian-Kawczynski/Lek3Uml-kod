public class Bil extends Fordon{
    public int dörrar;
    public int årmodell;

    public Bil(String märke, String regnr, int vikt, int dörrar, int årmodell){
        super(märke, regnr, vikt);
        this.dörrar=dörrar;
        this.årmodell = årmodell;
    }
}
