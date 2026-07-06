import java.util.ArrayList;

/**
 * Manages a collection of animals at a single location.
 */
public class Sanctuary {
    // TODO M5: Declare private fields: name (String), island (String),
    //          capacity (int), animals (ArrayList<Animal>)
    private String name;
    private String island;
    private int capacity;
    //(ArrayList<Animal>)
    // private ArrayList<String> sightings;
        //how to initialize arr list animals (ArrayList<Animal>)


    private ArrayList<Animal> animals;

    /**
     * TODO M5: Implement constructor
     */
    public Sanctuary(String name, String island, int capacity) {
        // TODO M5: Initialize all fields, create empty ArrayList
        this.name = name;
        this.island = island;
        this.capacity = capacity;
        this.animals = new ArrayList<>();
    }

    // TODO M5: Write getters for name, island, capacity, and animals
    public String getName(){
        return name;
    }
    public String getIsland(){
        return island;
    }
    public int getCapacity(){
        return capacity;
    }

    /**
     * Adds an animal to this sanctuary.
     * Rejects null animals, rejects if at capacity, rejects if animal's island
     * does not match this sanctuary's island.
     *
     * TODO M5: Implement addAnimal
     */
    public boolean addAnimal(Animal a) {
        // TODO M5: Validate and add
        if (a == null){
            return false;
        }
        //if capacity == full?
            //false if the sanctuary is at capacity.
            //how do i check is capacity is full, like there is a number set further down in the pdf, but thats
        //not here

        if (!a.getIsland().equals(island)){
            return false;
            //(!"success".equals(statusCheck))
            //!str1.equals(str2
        }
       // animals.add(a);
        animals.add(a);
        return true;
    }


    /**
     * Removes and returns the animal with the given ID, or null if not found.
     *
     * TODO M5: Implement removeAnimal
     */
    public Animal removeAnimal(int animalId) {
        // TODO M5: Find by ID, remove, and return
           /*  for (int i =0; i< animals.size(); i++){
            //search for the animals id which is an element in the array,
            //if there is correspoonding animals.animal id then delete a?
            if (animalId == animals.get(i).getAnimalId()){
                animals.remove(i);
            }
            //maybe not this maybe//
            */
                //will come back to this

        for (Animal a: animals) {
            if (a.getAnimalId() == animalId) {
                animals.remove(a);
                return a;

            }
            else{
                return null;
            }
        }
        return null;
    }

    /**
     * TODO M5: Implement getAnimalCount
     */
    public int getAnimalCount() {
        // TODO M5
        return animals.size();
    }

    /**
     * Returns a new ArrayList containing only animals of the given type.
     *
     * TODO M7: Implement getAnimalsOfType
     */
    public ArrayList<Animal> getAnimalsOfType(String type) {
        // TODO M7: Filter by getType()
        return new ArrayList<Animal>();
    }
    /**
     * Returns the total daily food cost for all animals, rounded to 2 decimal places.
     *
     * TODO M7: Implement getDailyFoodBudget
     */
    public double getDailyFoodBudget() {
        // TODO M7: Sum getDailyFoodCostTTD() for all animals
        return 0.0;
    }

    /**
     * Returns all animals that implement the Relocatable interface.
     * Hint: use instanceof.
     *
     * TODO M8: Implement getRelocatableAnimals
     */
    public ArrayList<Animal> getRelocatableAnimals() {
        // TODO M8: Filter using instanceof Relocatable
        return new ArrayList<Animal>();
    }

    /**
     * Returns the animal with the highest daily food cost, or null if empty.
     *
     * TODO M7: Implement getMostExpensiveAnimal
     */
    public Animal getMostExpensiveAnimal() {
        // TODO M7: Find max by getDailyFoodCostTTD()
        return null;
    }

    /**
     * Transfers an animal to another sanctuary.
     * If the animal does not implement Relocatable, the transfer fails:
     * re-add the animal to this sanctuary and return false.
     * Otherwise, call relocateTo on the animal, then addAnimal on target.
     *
     * TODO M8: Implement transferAnimal
     */
    public boolean transferAnimal(int animalId, Sanctuary target) {
        // TODO M8: Remove animal, check Relocatable, relocate, add to target
        return false;
    }

    /**
     * Prints each animal's toString, indented by 2 spaces.
     * <p>
     * TODO M5: Implement printRoster
     * u make no sense
     *
     * @return
     */
    public void printRoster() {
        // TODO M5: Loop and print
        for (Animal a: animals) {
            String base = String.format("      %s (%s) [%d]/[%d] animals", name, island, animals.getFirst().getAnimalId(), capacity);
            //no return, string base better

            // return String.format("#%03d %s '%s' (%, not needed

        }
        /*
        public void print(){
            String sanctuaryDetails = this.toString();
            System.out.println(sanctuaryDetails);
        }
        */

        //?
    }

    /**
     * Format: "Name (Island) [count/capacity animals]"
     * Example: "Caroni Bird Sanctuary (Trinidad) [12/50 animals]"
     *
     * TODO M5: Implement toString
     */
    @Override
    public String toString() {
        // TODO M5: Return formatted string
        return "name" + "island" + "capacity";
    }
}
