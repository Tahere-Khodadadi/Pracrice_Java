package ir.maktabsharif.springboot;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Users user = new Users();
        Ui ui = new Ui(user);
        ui.startMenu();

    }
}