public class Work {

    private User user;

    public Work(User user) {
        this.user = user;
    }

    private void showAdminMenu(){
        System.out.println("Что будем делать, Админ?");
    }

    private void showUserMenu(){
        System.out.println("Ты тупой");
    }

    public void showMenu() {
        switch (user.getRole()){
            case "ADMIN": showAdminMenu(); break;
            case "USER": showUserMenu(); break;
        }
    }

}
