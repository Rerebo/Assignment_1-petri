public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation = 1;
    private boolean alive = true;
    public Microbe(String name, String species, int energy, double size){
        if (name == null || name.isBlank()) this.name = "microbe";
        else this.name = name;
        // Bruh stupid bug, i swear this one is first and last one omw
        if (species == null || species.isBlank()) this.species = "unknown";
        else this.species = species; // Default for species

        if (energy >= 0 && energy <= 100) this.energy = energy;
        else this.energy = 50; // Default value for energy

        if (size >= 0.5 && size <= 10.0) this.size = size;
        else this.size = 1.0; // Default for size
    }
    // Genio, didn't know i could do this lmao
    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    public String getName() {
        return name;
    }
    //Def third time the charm
    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        this.name = name;
        return true;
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

    public String getSpecies() {
        return species;
    }

    public boolean setSize(double size) {
        if (size >= 0.5 && size <= 10.0){
            this.size = size;
            return true;
        }
        return false;
    }
    // how did i even do these mistakes
    public boolean eat(int food) {
        if (!isAlive() || food <= 0) {
            return false;
        }

        if (food >= 100 - energy) {
            energy = 100;
        } else {
            energy += food;
        }

        return true;
    }
    public int metabolism(){
        return ((int) Math.ceil(size*3));
    }
    public void live(){
        if (isAlive()){
            energy -= metabolism();
            if(energy <= 0){
                energy = 0;
                alive = false;
            }
        }
    }
    public boolean canDivide(){
        return (isAlive() && getEnergy()>=80);
    }
    @Override // Overriding default object function
    // Genuinely forgot abt this Assignment btw btw
    public String toString() {
        String status = isAlive() ? "alive" : "dead";
        // Replaced previous abhorrent and horrendous formatting with String.format. Also redid .1f frgot about it
        return String.format("%s (%s) \\ Generation: %d \\ Energy: %d \\ Size: %.1f \\ %s",
                name, species, generation, energy, size, status);
    }
    public Microbe divide(){
        if(!canDivide()){
            return null;
        }
        energy = energy/2;
        Microbe daughter = new Microbe(name+"-g"+(generation+1),species,energy,size); //New data for new Microbe
        daughter.generation += 1; // Incremented generation of the new Microbe
        return daughter;
    }
}
