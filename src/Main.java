public class Main{
    public static void main(String[] args){
        //Transport transport = new Car(250.5f, 2500f, "White", new byte[] {0,0,0});

        Truck truck = new Truck(5600f, new byte[] {1,1,1}, true);
        truck.setValues(250.5f, 2500f, "White", new byte[] {0,0,0}, true);
        System.out.println(truck.getValues());

    }
}