import java.util.ArrayList;
//why is this not changing?
    //maybe these
import java.util.List;
import java.util.TreeSet;

/**
 * Abstract base class for all animals in the conservation system.
 */
public abstract class Animal {
    // TODO M1: Declare static nextId field, starting at 1- done
    private static int nextId = 1;


    // TODO M1: Declare private fields:
    private int animalId;
    private String species;
    private String nickname;
    private String island;
    private double weightKg;
    private String healthStatus;

    //   animalId (int), species (String), nickname (String),
    //   island (String), weightKg (double), healthStatus (String)

    // TODO M4: Declare private ArrayList<String> sightings field
    private ArrayList<String> sightings;

    /**
     * Constructor: assigns auto-incremented ID, validates all parameters.
     * Species, nickname, island must not be null or empty.
     * weightKg must be > 0.
     * healthStatus must be "Healthy", "Injured", or "Critical".
     * <p>
     * TODO M1: Implement constructor with validation
     * TODO M4: Initialize sightings list
     */
    public Animal(String species, String nickname, String island, double weightKg, String healthStatus) {
        // TODO M1: Validate parameters and assign fields
        // TODO M1: Auto-assign animalId from nextId, then increment nextId
        // TODO M4: Initialize sightings ArrayList
        this.species = species;
        if (species == null || species.trim().isEmpty()) {
            throw new IllegalArgumentException("Species cannot be null or empty");
        }
        this.nickname = nickname;
        if (nickname == null || nickname.trim().isEmpty()) {
            throw new IllegalArgumentException("Nickname cannot be null or empty");
        }
        this.island = island;
        if (island == null || island.trim().isEmpty()) {
            throw new IllegalArgumentException("Island cannot be null or empty");
        }
        //validate these three, after trimming;

        this.weightKg = weightKg;
        if (weightKg < 0) {
            throw new IllegalArgumentException("Weight Cannot be less than 0");
        }
        this.healthStatus = healthStatus;
        if (healthStatus.equals("Healthy") || healthStatus.equals("Injured") || healthStatus.equals("Critical")) {
            throw new IllegalArgumentException("Health Status can be no other option");
        }

        animalId = nextId;
        //nextId = nextId +1;
        nextId ++;

        this.sightings = new ArrayList<String>();
    }


    // TODO M1: Write getters for all fields (getAnimalId, getSpecies, getNickname,
    //          getIsland, getWeightKg, getHealthStatus)

    public int getAnimalId() {
        return animalId;
    }
    //might not need to be in animal

    public String getSpecies() {
        return species;
    }

    public String getNickname() {
        return nickname;
    }

    public String getIsland() {
        return island;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    // TODO M2: Write setIsland(String island) method
    public void setIsland(String island) {
        this.island = island;

    }

    // TODO M4: Write getSightings() getter that returns the ArrayList<String>
    protected ArrayList<String> getSightings() {
        return sightings;
        //should ir be sightings or (sightings)
    }

    /**
     * Updates the health status after validation.
     * TODO M1: Implement updateHealth
     */
    public void updateHealth(String newStatus) {
        // TODO M1: Validate newStatus and update the field
        //same as before maybe?
        if (newStatus.equals("Healthy") || newStatus.equals("Injured") || newStatus.equals("Critical")) {
            throw new IllegalArgumentException("Health Status can be no other option");
        }
        else{
            healthStatus = newStatus;
        }
    }

    /**
     * Returns the animal type: "Bird", "Reptile", or "Marine".
     * TODO M2: Declare as abstract
     */
    public abstract String getType();

    /**
     * Returns the daily food cost in TTD. Varies by subclass.
     * TODO M2: Declare as abstract
     */
    public abstract double getDailyFoodCostTTD();

    /**
     * Format: "#%03d %s '%s' (%s) [%s] %.2f kg - %s"
     * Example: "#001 Scarlet Ibis 'Ruby' (Trinidad) [Bird] 0.35 kg - Healthy"
     * <p>
     * TODO M1: Implement toString
     */
    @Override
    public String toString(){
        return String.format("#%03d %s '%s' (%s) [%s] %.2f kg - %s", animalId, species, nickname, island, getType(), weightKg, healthStatus);
        //#001 Scarlet Ibis 'Ruby' (Trinidad) [Bird] 0.35 kg - Healthy
        //format("#%03d %s '%s' (%s) [%s] %.2f kg - %s", ...).
        // return String.format("%63s\t%63s\t%10d", title, author, numberOfPages);
        //missing type, but i have to call type from another tab
    }


    /**
     * Two animals are equal if they have the same animalId.
     * <p>
     * TODO M5: Implement equals
     *
     */
    @Override
    public boolean equals(Object obj) {
        // TODO M5: Implement equality by animalId
        return false;
    }

    /**
     * TODO M5: Implement hashCode based on animalId
     */
    @Override
    public int hashCode() {
        // TODO M5: Return hash based on animalId
        return 0;
    }



    //how to run it

}