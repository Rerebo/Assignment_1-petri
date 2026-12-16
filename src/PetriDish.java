public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) this.label = "dish";
        else {
            this.label = label;
        }
        if (capacity<1 || capacity>100){
            slots = new Microbe[10];
        }
        else{
            slots = new Microbe[capacity];
        }
        tickNumber = 0;
    }
    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }
    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) {
            return false;
        }
        slots[count] = m;
        count++;
        return true;
    }
    public Microbe get(int index) {
        if (index > -1 && index < count) {
            return slots[index];
        }
        return null;
    }
    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }
    // Decided to add random fun
    public void feedOne(int portion, int choice) {
            slots[choice].eat(portion);
    }
    public int tick() { // Haha, tick minecraft
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        int daughtersAdded = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (daughter != null) {
                if (add(daughter)) {
                    daughtersAdded++;
                }
            }
        }

        return daughtersAdded;
    }

    public int countAlive() {
        int aliveCount = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (best == null || slots[i].getEnergy() > best.getEnergy()) {
                    best = slots[i];
                }
            }
        }
        return best;
    }

    public double averageEnergy() {
        int aliveCnt = 0;
        double total = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                total += slots[i].getEnergy();
                aliveCnt++;
            }
        }

        if (aliveCnt == 0) {
            return 0;
        }
        return total / aliveCnt;
    }

    public int removeDead() {
        int index = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[index] = slots[i];
                index++; // Slides and replaces(removes) Dead cells
            }
        }

        int removed = count - index;
        for (int i = index; i < count; i++) {
            slots[i] = null;
        }

        count = index;
        return removed;
    }

    public void printReport() {
        // Remembered to use printf for formatting this time.
        System.out.printf("||| %s \\ Tick: %d \\ Alive: %d \\ Count: %d/%d |||\n",
                label, tickNumber, countAlive(), count, getCapacity());
        for (int i = 0; i < count; i++) {
            System.out.println(slots[i].toString());
        }
    }

    @Override
    public String toString() {
        return String.format("%s: %d/%d (alive: %d, avg energy: %.1f)",
                label, count, getCapacity(), countAlive(), averageEnergy());
    }
}