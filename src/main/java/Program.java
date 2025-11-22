import java.util.Scanner;

public class Program {

    private User[] dataBase;

    private int countUsers;

    public Program(){
        dataBase = new User[100];
        dataBase[0] = new User("Marat", "12345", "ADMIN");
        dataBase[1] = new User("Evrey", "tyguio", "USER");
        dataBase[2] = new User("Gensek42", "4242", "USER");
        dataBase[3] = new User("Goyda52", "5252", "USER");

        countUsers = 4;
    }

    public void run() {
        User user = signIn();
        if (user != null) {
            System.out.println("Добро пожаловать, " + user.getLogin());
            new Work(user).showMenu();
        } else {
            System.out.println("Неверный логин или пароль");
        }
    }


    public User signIn(){
        // ввод с консоли
        Scanner scanner = new Scanner(System.in);
        // checkUser
        System.out.println("Введите логин: ");
        String login = scanner.nextLine();
        System.out.println("Введите пароль: ");
        String password = scanner.nextLine();

        User user = checkUser(login, password);
        return user;
    }

    private User checkUser(String login, String password){
        for (int i = 0; i < countUsers; i++) {
            if (dataBase[i].getLogin().equals(login) && dataBase[i].getPassword().equals(password)){
                return dataBase[i];
            }
        }
        return null;
    }
}
