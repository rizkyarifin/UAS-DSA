package soal1;

public abstract class Transportation {
    private String name;

    public Transportation(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract int getCapacity();

    public void showInfo() {
        System.out.println("Transportasi: " + name);
        System.out.println("Total Kapasitas: " + getCapacity());
    }
}

