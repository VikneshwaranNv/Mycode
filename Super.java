class Employee {
    String role = "General Employee";

    Employee(String name) {
        System.out.println("Employee Name: " + name);
    }

    void work() {
        System.out.println("Handling basic office tasks.");
    }
}

class Manager extends Employee {
    String role = "Team Manager";

    Manager(String name) {
        super(name);
    }

    @Override
    void work() {
        super.work();
        System.out.println("Managing team schedules and projects.");
    }

    void showDetails() {
        System.out.println("Child Role: " + role);
        System.out.println("Parent Role: " + super.role);
        work();
    }
}

public class Super{
    public static void main(String[] args) {
        Manager mgr = new Manager("Priya");
        mgr.showDetails();
    }
}
