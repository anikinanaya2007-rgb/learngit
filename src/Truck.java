public class Truck extends Transport{
    private boolean isLoaded;

    public Truck(float weight, byte[] coordinates){
       super(weight , coordinates);
    }


    public Truck(float weight, byte[] coordinates, boolean isLoaded){
        super(weight , coordinates);
        this.isLoaded = isLoaded;
    }

    @Override
    public boolean stopObject() {
        this.speed = 0;
        return true;
    }

    @Override
    public void moveObject(float speed) {
        System.out.println("Our object moves with speed: "+ speed);

    }

    @Override
    protected String getValues() {
        System.out.println(super.getValues());
        return getLoaded();
    }

    public void setValues(float speed, float weight, String color, byte[] coordinates, boolean isLoaded){
        super.setValues(speed, weight, color, coordinates);
        System.out.println("Second method");
        this.isLoaded = isLoaded;
    }

    public void setLoaded(boolean loaded){
        this.isLoaded = loaded;
    }

    public String getLoaded(){
        if(isLoaded) return "Truck is loaded. ";
        else return "Truck is NOT loaded. ";
    }
}

