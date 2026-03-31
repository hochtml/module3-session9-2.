package ra.entity;
import java.util.Scanner;

public abstract class Pet {
    protected String petId;
    protected String petName;
    protected int age;

    public Pet() {
    }

    public Pet(String petId, String petName, int age) {
        this.petId = petId;
        this.petName = petName;
        this.age = age;
    }

    // Getter/Setter
    public String getPetId() {
        return petId;
    }

    public void setPetId(String petId) {
        this.petId = petId;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Input
    public void inputData(Scanner scanner) {
        System.out.print("Nhập mã thú cưng (C/D + 3 số): ");
        this.petId = scanner.nextLine();

        System.out.print("Nhập tên (20-50 ký tự): ");
        this.petName = scanner.nextLine();

        System.out.print("Nhập tuổi (>0): ");
        this.age = Integer.parseInt(scanner.nextLine());
    }

    // Display
    public void displayData() {
        System.out.printf("ID: %s | Tên: %s | Tuổi: %d\n", petId, petName, age);
    }

    // Abstract
    public abstract void speak();
}