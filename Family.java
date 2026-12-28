interface FamilyBusiness {
    default void businessRole() {
        System.out.println("Business: Manages the family textile shop.");
    }
}

class Grandparent {
    String familyName = "Sharma";
    String hometown = "Madurai";

    Grandparent(String grandParentName) {
        System.out.println("Grandparent: " + grandParentName + " " + familyName);
    }

    void familyInfo() {
        System.out.println("Hometown: " + hometown);
    }
}

class Parent extends Grandparent {
    String generation = "Second Generation";

    Parent(String grandParentName, String parentName) {
        super(grandParentName);
        System.out.println("Parent: " + parentName + " " + super.familyName);
    }

    @Override
    void familyInfo() {
        super.familyInfo();
        System.out.println("Generation: " + generation);
    }
}

class Child extends Parent {
    String generation = "Third Generation";

    Child(String grandParentName, String parentName, String childName) {
        super(grandParentName, parentName);
        System.out.println("Child: " + childName + " " + super.familyName);
    }

    @Override
    void familyInfo() {
        super.familyInfo();
        System.out.println("Parent Generation: " + super.generation);
        System.out.println("Current Generation: " + generation);
    }
}

class Cousin extends Grandparent implements FamilyBusiness {
    String role = "Managing Partner";

    Cousin(String grandParentName, String cousinName) {
        super(grandParentName);
        System.out.println("Cousin: " + cousinName + " " + super.familyName);
    }

    @Override
    public void businessRole() {
        FamilyBusiness.super.businessRole();
        System.out.println("Cousin Responsibility: Handles daily accounts.");
    }

    void showCousin() {
        System.out.println("Roots: " + super.hometown);
        System.out.println("Role: " + role);
        businessRole();
    }
}

public class Family {
    public static void main(String[] args) {
        System.out.println("--- Multilevel: Grandparent -> Parent -> Child ---");
        Child c = new Child("Raghavan", "Suresh", "Kavya");
        c.familyInfo();

        System.out.println("\n--- Hierarchical & Hybrid: Grandparent + FamilyBusiness -> Cousin ---");
        Cousin cousin = new Cousin("Raghavan", "Vikram");
        cousin.showCousin();
    }
}
