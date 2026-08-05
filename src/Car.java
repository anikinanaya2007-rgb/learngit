public class Car extends Transport {

    public Car(float speed, float weight, String color, byte[] coordinates) {
        super(speed, weight, color, coordinates);
    }

    @Override
    public void moveObject(float speed) {
        System.out.println("Our object moves with speed: "+ speed);

    }

    @Override
    public boolean stopObject() {
        this.speed = 0;
        return true;
    }
}
