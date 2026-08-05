public abstract class Transport {

    protected float speed, weight;
    protected String color;
    protected byte[] coordinates;

    public Transport(float speed, float weight, String color, byte[] coordinates){
        System.out.println("Object created. ");
        setValues(speed, weight, color, coordinates);

    }
    public Transport(float weight, byte[] coordinates){
        this.weight = weight;
        this.coordinates = coordinates;
    }

    public abstract void moveObject(float speed);
    public abstract boolean stopObject();

    protected void setValues(float speed, float weight, String color, byte[] coordinates){
        this.speed = speed;
        this.weight = weight;
        this.color = color;
        this.coordinates = coordinates;
    }
    protected String getValues(){
        String info = "Object speed: "+ this.speed+ "\nWeight: "+ this.weight+ "\nColor: "+ this.color+ "\n";
        String infoCoordinates = "Coordinates: \n";
        for(int i = 0; i < coordinates.length; i++){
            infoCoordinates += coordinates[i] + "\n";
        }
        return info + infoCoordinates;
    }
}
