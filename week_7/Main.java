public class Main {
    public static void main(String[] args) {
        Appliances a1 = new WashingMachine("LG");
        a1.displayBrand();
        a1.turnOn();
        a1.operate();
        a1.turnOff();

        System.out.println();

        Appliances a2 = new Refrigerator("Panasonic");
        a2.displayBrand();
        a2.turnOn();
        a2.operate();
        a2.turnOff();
    }
}