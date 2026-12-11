package Pertemuan8;

class Employee {
    int salary = 8000000;
}

class Lecturer extends Employee {
    int tunjangan = 5000000;
}

class Staff extends Employee {
    int bonus = 2000000;
}

class Quiz1Employee {
    public static void main(String args[]) {
        Lecturer E1 = new Lecturer();

        System.out.println("=== Salary Lecturer ===");
        System.out.println("Lecturer in UEU");
        System.out.println("Salary : " + E1.salary + "\nTunjangan : " + E1.tunjangan);
        System.out.println("Total : " + (E1.salary + E1.tunjangan));

        Staff E2 = new Staff();

        System.out.println("\n=== Salary Staff ===");
        System.out.println("Staff in UEU");
        System.out.println("Salary : " + E2.salary + "\nBonus : " + E2.bonus);
        System.out.println("Total : " + (E2.salary + E2.bonus));
    }
}
