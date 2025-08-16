package soal1;

public class Train extends Transportation {
    private int numCarriages;
    private int capacityPerCarriage;

    public Train(String name, int numCarriages, int capacityPerCarriage) {
        super(name);
        this.numCarriages = numCarriages;
        this.capacityPerCarriage = capacityPerCarriage;
    }

    @Override
    public int getCapacity() {
        return numCarriages * capacityPerCarriage;
    }

    @Override
    public void showInfo() {
        System.out.println("Kereta Api: " + getName());
        System.out.println("Jumlah Gerbong: " + numCarriages);
        System.out.println("Kapasitas per Gerbong: " + capacityPerCarriage);
        System.out.println("Total Kapasitas: " + getCapacity());
    }
}

