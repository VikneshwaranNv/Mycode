interface LoanApproval {
    default void approveLoan() {
        System.out.println("Loan Status: Verified for standard bank approval.");
    }
}

class Bank {
    String branch = "Main Branch";

    Bank(String bankName) {
        System.out.println("Bank: " + bankName);
    }

    void details() {
        System.out.println("Location: " + branch);
    }
}

class BankEmployee extends Bank {
    String role = "Clerk";
    double salary = 30000;

    BankEmployee(String bankName, String empName) {
        super(bankName);
        System.out.println("Employee Name: " + empName);
    }

    @Override
    void details() {
        super.details();
        System.out.println("Role: " + role + " | Base Salary: " + salary);
    }
}

class BranchManager extends BankEmployee {
    String role = "Branch Manager";
    double bonus = 15000;

    BranchManager(String bankName, String empName) {
        super(bankName, empName);
    }

    @Override
    void details() {
        super.details();
        System.out.println("Promoted From: " + super.role);
        System.out.println("Current Role: " + role + " | Total Salary: " + (super.salary + bonus));
    }
}

class LoanOfficer extends Bank implements LoanApproval {
    String role = "Loan Officer";

    LoanOfficer(String bankName, String officerName) {
        super(bankName);
        System.out.println("Officer Name: " + officerName);
    }

    @Override
    public void approveLoan() {
        LoanApproval.super.approveLoan();
        System.out.println("Officer Action: Final loan sanctioned.");
    }

    void showOfficer() {
        System.out.println("Assigned Branch: " + super.branch);
        System.out.println("Designation: " + role);
        approveLoan();
    }
}

public class Banking {
    public static void main(String[] args) {
        System.out.println("--- Multilevel: Bank -> BankEmployee -> BranchManager ---");
        BranchManager bm = new BranchManager("State Bank", "Arun");
        bm.details();

        System.out.println("\n--- Hierarchical & Hybrid: Bank + LoanApproval -> LoanOfficer ---");
        LoanOfficer lo = new LoanOfficer("State Bank", "Divya");
        lo.showOfficer();
    }
}
