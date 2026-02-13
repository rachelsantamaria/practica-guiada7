
import java.util.ArrayList;

public class PetManager {

    private ArrayList<Pet> pets;

    public PetManager() {
        this.pets = new ArrayList<>();
    }

    public boolean addPet(Pet pet) {

        if (pet == null) {
            return false;

        }
        pets.add(pet);
        return true;
    }

    public boolean removePet(Pet pet) {
        return pets.remove(pet);
    }

    public ArrayList<Pet> getPets() {
        return new ArrayList<>(pets);
    }

    public boolean updatePets(Pet pet, int index) {

        if (index >= 0 && index < pets.size()) {
            pets.set(index, pet);
            return true;
        } else {
            IOManager.printMessage("Index past the total counter");
            return false;
        }

    }
}
