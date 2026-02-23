 package lab3;

public class Employe extends Person {
    String surname;

    Employe(String name, String surname, int age, String address, String gender) {
        super(name, age, address, gender);
        this.surname = surname;
    }
    void print () {
        super.print();
        System.out.println("Surname: " + surname);
    }
}
