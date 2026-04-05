package facade;
public class GameConsole {
    public void turnOn() {
        System.out.println("Игровая консоль включена");
    }
    public void turnOff() {
        System.out.println("Игровая консоль выключена");
    }
    public void startGame(String game) {
        System.out.println("Запущена игра: " + game);
    }
}