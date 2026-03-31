package ra.presentation;

import ra.entity.Cat;
import ra.entity.Dog;
import ra.entity.Pet;

import java.util.ArrayList;
import java.util.Scanner;

public class PetManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Pet> petList = new ArrayList<>();

        do {
            System.out.println("******** QUẢN LÝ THÚ CƯNG ********");
            System.out.println("1. Hiển thị danh sách");
            System.out.println("2. Thêm thú cưng");
            System.out.println("3. Gọi tiếng kêu");
            System.out.println("4. Xóa thú cưng");
            System.out.println("5. Tìm theo tên");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    for (Pet p : petList) {
                        p.displayData();
                    }
                    break;

                case 2:
                    System.out.print("Chọn loại (1.Dog - 2.Cat): ");
                    int type = Integer.parseInt(scanner.nextLine());

                    Pet pet;
                    if (type == 1) {
                        pet = new Dog();
                    } else {
                        pet = new Cat();
                    }

                    pet.inputData(scanner);
                    petList.add(pet);
                    break;

                case 3:
                    for (Pet p : petList) {
                        p.displayData();
                        p.speak();
                    }
                    break;

                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    String id = scanner.nextLine();

                    petList.removeIf(p -> p.getPetId().equals(id));
                    break;

                case 5:
                    System.out.print("Nhập tên cần tìm: ");
                    String name = scanner.nextLine();

                    for (Pet p : petList) {
                        if (p.getPetName().toLowerCase().contains(name.toLowerCase())) {
                            p.displayData();
                        }
                    }
                    break;

                case 6:
                    System.exit(0);

                default:
                    System.out.println("Sai lựa chọn!");
            }

        } while (true);
    }
}