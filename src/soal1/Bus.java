package soal1;

public class Bus extends Transportation {
    private int seatCapacity;

    public Bus(String name, int seatCapacity) {
        super(name);
        this.seatCapacity = seatCapacity;
    }

    @Override
    public int getCapacity() {
        return seatCapacity;
    }

    @Override
    public void showInfo() {
        System.out.println("Bus: " + getName());
        System.out.println("Kapasitas Kursi: " + seatCapacity);
        System.out.println("Total Kapasitas: " + getCapacity());
    }
}

