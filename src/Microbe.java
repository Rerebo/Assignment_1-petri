public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation = 1;
    private boolean alive = true;
    public Microbe(String name, String species, int energy, double size){
        if (!name.isBlank()) this.name = name;
        else this.name = "microbe"; // Default for name

        if (!species.isBlank()) this.species = species;
        else this.species = "unknown"; // Default for species

        if (energy<100 && energy>0) this.energy = energy;
        else this.energy = 50; // Default value for energy

        if (size>0.5 && size<10.0) this.size = size;
        else this.size = 1.0; // Default for size
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEnergy() {
        return energy;
    }


    public int getGeneration() {
        return generation;
    }


    public boolean isAlive() {
        return alive;
    }


    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }
}
