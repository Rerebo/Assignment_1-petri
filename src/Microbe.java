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
    public Microbe(String name, String species){
        if (!name.isBlank()) this.name = name;
        else this.name = "microbe"; // Default for name

        if (!species.isBlank()) this.species = species;
        else this.species = "unknown"; // Default for species
        this.size = 1.0;
        this.energy = 50;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String name) {
        if (!name.isBlank()) {
            this.name = name;
            return true;
        }
        return false;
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

    public boolean setSize(double size) {
        if (size>0.5 && size<10.0){
            this.size = size;
            return true;
        }
        return false;
    }
    public boolean eat(int food){
        if(food <= 0 || !isAlive()){
            return false;
        }
        energy = Math.min(food + energy, 100);
        return true;
    }
    public int metabolism(){
        return ((int) Math.ceil(size*3));
    }
    public void live(){
        if (isAlive()){
            energy-=metabolism();
            if(energy<0){
                energy = 0;
                alive = false;
            }
        }
    }
    public boolean canDivide(){
        return (isAlive() && getEnergy()>=80);
    }
    public String toString(){
        return "name: "+name+
                " species: "+species+
                " energy: "+energy+
                " size: "+size+" generation: "+generation+" alive: "+alive;
    }
    public Microbe divide(){
        if(!canDivide()){
            return null;
        }
        energy = energy/2;
        Microbe daughter = new Microbe(name+" -g"+(generation+1),species,energy,size); //New data for new Microbe
        daughter.generation += 1; // Incremented generation of the new Microbe
        return daughter;
    }
}
