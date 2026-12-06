package ir.maktabsharif.springboot;


import java.util.Scanner;

public class Ui {
    private Users user;

    public Ui(Users user) {
        this.user = user;
    }

    Scanner scan = new Scanner(System.in);

    public void startMenu() {
        while (true) {
            System.out.println("Manage Users : ");
            System.out.println("1. Add User : ");
            System.out.println("2. Show All Users : ");
            System.out.println("3. Delete User : ");
            System.out.println("4.  Search with Role :");
            int choice = scan.nextInt();
            scan.nextLine();
            switch (choice) {
                case 1 -> addUsers();
                case 2 ->showAllUsers();
                case 3->deleteUsers();
                case 4->searchRoll();
                case 5 -> {
                    System.out.println("Exit");
                    return;
                }

                default -> System.out.println("Wrong choice");

            }
        }

    }

    private void searchRoll() {
        System.out.println("Searching for Roll :");
        System.out.println("1. Enter Roll : ");
        String roll = scan.nextLine();
        user.searchRole(roll);
    }

    private void deleteUsers() {
        System.out.println("Delete Users : ");
        System.out.println("Please enter the id you want to delete");
         Long id = scan.nextLong();
         user.deleteUser(id);
    }

    private void showAllUsers() {
        System.out.println("Show All Users");

        user.showAllUsers();
    }

    private void addUsers() {
        System.out.println("Add User Page:");
        System.out.println("How many User do want to add :");
        int addUser=scan.nextInt();
        scan.nextLine();

        for(int i=0;i<addUser;i++){
            Users user = new Users();
            user.saveUser(user);
        }


    }
}
