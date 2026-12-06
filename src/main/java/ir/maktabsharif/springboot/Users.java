package ir.maktabsharif.springboot;

import java.util.*;

public class Users {

    private static Set<Long> ids = new HashSet<>();
    private static List<Users> usersList = new ArrayList<>();
    private static Set<String> emails = new HashSet<>();
    private Long id;
    private String username;
    private int age;
    private String email;
    private Roles role;

    Scanner sc = new Scanner(System.in);

    public Users() {

    }

    public Users(Long id, String username, int age, String email, Roles role) {
        this.id = id;
        this.username = username;
        this.age = age;
        this.email = email;
        this.role = role;

    }

    public static Set<String> getEmails() {
        return emails;
    }

    public static void setEmails(Set<String> emails) {
        Users.emails = emails;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public Roles getRole() {
        return role;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(Roles role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "id is " + id + " username is " + username
                + " age is " + age + " email is " + email + " role is " + role;

    }

    public void saveUser(Users user) {
        System.out.println("Enter id : ");
        Long newId = sc.nextLong();

        if (ids.contains(newId)) {
            System.out.println("Username is already in use please choose another one");
            return;
        }

        user.setId(newId);

        System.out.println("Enter username : ");
        user.setUsername(sc.nextLine());
        sc.nextLine();
        System.out.println("Enter age : ");
        user.setAge(sc.nextInt());
        sc.nextLine();

        System.out.println("Enter email : ");
        String email = sc.nextLine();

        if (emails.contains(email)) {
            System.out.println("Email is already in use please choose another one");
            return;
        }

        user.setEmail(email);
        System.out.println("Enter role : " + "Student/Teacher/Manager");
        user.setRole(Roles.valueOf(sc.nextLine()));
        System.out.println("user add successfully!");

        ids.add(newId);
        usersList.add(user);

    }

    public void showAllUsers() {

        if (usersList.isEmpty()) {
            System.out.println("User list is empty!");
            return;
        }

        for (Users user : usersList) {
            System.out.println(user);
        }

    }

    public void deleteUser(Long id) {
        if (ids.contains(id)) {
            for (Users user : usersList) {
                if (user.getId().equals(id)) {
                    usersList.remove(user);
                }
            }
        } else {
            System.out.println("User does not exist!");
        }

    }

    public List<Users> searchRole(String role) {

        for (Users user : usersList) {
            if (user.getRole().equals(role)) {
                return usersList;
            }
        }
        return new ArrayList<>();
    }


}



