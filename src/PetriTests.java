public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;
    // check func from requirements
    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m1 = new Microbe("Amir", "E.coli", 60, 1.5);
        Microbe m2 = new Microbe("Bobby", "Bacillus");
        check("Normal 1: constructors, getters, and metabolism",
                "Amir".equals(m1.getName())
                        && "E.coli".equals(m1.getSpecies())
                        && m1.getEnergy() == 60
                        && m1.getSize() == 1.5
                        && m1.getGeneration() == 1
                        && m1.isAlive()
                        && m1.metabolism() == 5
                        && m2.getEnergy() == 50
                        && m2.getSize() == 1.0);

        boolean renamed = m2.setName("Bobby Jr.");
        boolean resized = m2.setSize(2.0);
        boolean heAteThem = m2.eat(20);
        Microbe parent = new Microbe("Bob", "Bacillus", 81, 1.5);
        Microbe daughter = parent.divide();
        check("Normal 2: setters, eating, and division",
                renamed && resized && heAteThem
                        && "Bobby Jr.".equals(m2.getName())
                        && m2.getSize() == 2.0
                        && m2.getEnergy() == 70
                        && daughter != null
                        && parent.getEnergy() == 40
                        && daughter.getEnergy() == 40
                        && "Bob-g2".equals(daughter.getName())
                        && daughter.getGeneration() == 2
                        && daughter.getSize() == 1.5
                        && "Bacillus".equals(daughter.getSpecies()));

        PetriDish dish = new PetriDish("Simulakr", 5);
        Microbe a = new Microbe("A", "S1", 40, 1.0);
        Microbe b = new Microbe("B", "S2", 70, 1.0);
        Microbe c = new Microbe("C", "S1", 70, 1.0);
        boolean added = dish.add(a) && dish.add(b) && dish.add(c);
        check("Normal 3: dish add, get, strongest tie, and average",
                added
                        && dish.getCapacity() == 5
                        && dish.getCount() == 3
                        && dish.get(0) == a
                        && dish.get(1) == b
                        && dish.get(3) == null
                        && dish.countAlive() == 3
                        && dish.strongest() == b
                        && Math.abs(dish.averageEnergy() - 60.0) < 1e-9);

        PetriDish worldOfSin = new PetriDish("Sim", 6);
        Microbe wicked = new Microbe("Doomed", "S1", 2, 1.0);
        Microbe blessed = new Microbe("Blessed", "S1", 85, 1.0);
        worldOfSin.add(wicked);
        worldOfSin.add(blessed);
        int daughtersAdded = worldOfSin.tick();
        Microbe tickDaughter = worldOfSin.get(2);
        boolean tickWorked = worldOfSin.getTickNumber() == 1
                && daughtersAdded == 1
                && worldOfSin.getCount() == 3
                && !wicked.isAlive()
                && blessed.getEnergy() == 41
                && tickDaughter != null
                && tickDaughter.getEnergy() == 41
                && "Blessed-g2".equals(tickDaughter.getName());
        int removed = worldOfSin.removeDead();
        Microbe compactedDaughter = worldOfSin.get(1);
        check("Normal 4: tick and removeDead compaction",
                tickWorked
                        && removed == 1
                        && worldOfSin.getCount() == 2
                        && worldOfSin.get(0) == blessed
                        && compactedDaughter != null
                        && "Blessed-g2".equals(compactedDaughter.getName())
                        && worldOfSin.get(2) == null);

        Microbe minEdge = new Microbe("Min", "S1", 0, 0.5);
        Microbe maxEdge = new Microbe("Max", "S1", 100, 10.0);
        Microbe resizeEdge = new Microbe("Resize", "S1");
        boolean acceptedMin = resizeEdge.setSize(0.5);
        int minMetabolism = resizeEdge.metabolism();
        boolean acceptedMax = resizeEdge.setSize(10.0);
        check("Boundary 1: inclusive energy and size limits",
                minEdge.getEnergy() == 0
                        && minEdge.getSize() == 0.5
                        && minEdge.isAlive()
                        && maxEdge.getEnergy() == 100
                        && maxEdge.getSize() == 10.0
                        && maxEdge.metabolism() == 30
                        && acceptedMin
                        && minMetabolism == 2
                        && acceptedMax
                        && resizeEdge.getSize() == 10.0);

        Microbe zeroEnergy = new Microbe("Zero", "S1", 0, 1.0);
        Microbe exactZero = new Microbe("Exact", "S1", 3, 1.0);
        boolean startsAlive = zeroEnergy.isAlive() && exactZero.isAlive();
        zeroEnergy.live();
        exactZero.live();
        Microbe energy79 = new Microbe("E79", "S1", 79, 1.0);
        Microbe energy80 = new Microbe("E80", "S1", 80, 1.0);
        check("Boundary 2: death at zero and division threshold",
                startsAlive
                        && !zeroEnergy.isAlive() && zeroEnergy.getEnergy() == 0
                        && !exactZero.isAlive() && exactZero.getEnergy() == 0
                        && !energy79.canDivide()
                        && energy80.canDivide());

        Microbe capped = new Microbe("Capped", "S1", 90, 1.0);
        boolean heAteThemBig = capped.eat(Integer.MAX_VALUE);
        PetriDish oneShot = new PetriDish("One", 1);
        Microbe solo = new Microbe("Solo", "S1", 90, 1.0);
        oneShot.add(solo);
        int lostDaughters = oneShot.tick();
        check("Boundary 3: food cap and daughter lost when dish is full",
                heAteThemBig
                        && capped.getEnergy() == 100
                        && lostDaughters == 0
                        && oneShot.getCount() == 1
                        && solo.getEnergy() == 43);

        Microbe nullInputs = new Microbe(null, null, -1, Double.NaN);
        Microbe blankInputs = new Microbe("   ", "\t", 101, 0.49);


        check("Invalid 1: constructor defaults",
                "microbe".equals(nullInputs.getName())
                        && "unknown".equals(nullInputs.getSpecies())
                        && nullInputs.getEnergy() == 50
                        && nullInputs.getSize() == 1.0
                        && "microbe".equals(blankInputs.getName())
                        && "unknown".equals(blankInputs.getSpecies())
                        && blankInputs.getEnergy() == 50
                        && blankInputs.getSize() == 1.0);

        Microbe invalid = new Microbe("Keep", "S1", 25, 1.0);
        boolean rejectedNames = !invalid.setName(null) && !invalid.setName("  ");
        boolean rejectedSizes = !invalid.setSize(0.49)
                && !invalid.setSize(10.01)
                && !invalid.setSize(Double.NaN)
                && !invalid.setSize(Double.POSITIVE_INFINITY);
        boolean rejectedFood = !invalid.eat(0) && !invalid.eat(-5);
        Microbe dead = new Microbe("Dead", "S1", 0, 1.0);
        dead.live();
        boolean rejectedDeadFood = !dead.eat(10);
        check("Invalid 2: setters and eating reject invalid inputs",
                rejectedNames && rejectedSizes && rejectedFood && rejectedDeadFood
                        && "Keep".equals(invalid.getName())
                        && invalid.getSize() == 1.0
                        && invalid.getEnergy() == 25
                        && dead.getEnergy() == 0);

        PetriDish nullDish = new PetriDish(null, 0);
        PetriDish blankDish = new PetriDish("   ", 101);
        check("Invalid 3: dish defaults, null add, and bad indexes",
                "dish".equals(nullDish.getLabel())
                        && nullDish.getCapacity() == 10
                        && "dish".equals(blankDish.getLabel())
                        && blankDish.getCapacity() == 10
                        && !blankDish.add(null)
                        && blankDish.get(-1) == null
                        && blankDish.get(0) == null
                        && blankDish.countAlive() == 0
                        && blankDish.strongest() == null
                        && blankDish.averageEnergy() == 0.0);

        System.out.println("Passed: " +passed+ "\nFailed: "+failed);
    }
}
