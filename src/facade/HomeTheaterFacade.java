package facade;
public class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audioSystem;
    private DVDPlayer dvdPlayer;
    private GameConsole gameConsole;
    public HomeTheaterFacade(TV tv, AudioSystem audioSystem, DVDPlayer dvdPlayer, GameConsole gameConsole) {
        this.tv = tv;
        this.audioSystem = audioSystem;
        this.dvdPlayer = dvdPlayer;
        this.gameConsole = gameConsole;
    }
    public void watchMovie(String movie) {
        System.out.println("=== Режим: Просмотр фильма ===");
        tv.turnOn();
        tv.setInput("DVD");
        audioSystem.turnOn();
        audioSystem.setVolume(20);
        dvdPlayer.play(movie);
    }
    public void playGame(String game) {
        System.out.println("=== Режим: Игра ===");
        tv.turnOn();
        tv.setInput("HDMI / Console");
        audioSystem.turnOn();
        audioSystem.setVolume(18);
        gameConsole.turnOn();
        gameConsole.startGame(game);
    }
    public void listenToMusic() {
        System.out.println("=== Режим: Музыка ===");
        tv.turnOn();
        tv.setInput("AUDIO");
        audioSystem.turnOn();
        audioSystem.setVolume(25);
        System.out.println("Музыкальный режим активирован");
    }
    public void setVolume(int volume) {
        audioSystem.setVolume(volume);
    }
    public void turnOffSystem() {
        System.out.println("=== Выключение всей системы ===");
        dvdPlayer.stop();
        gameConsole.turnOff();
        audioSystem.turnOff();
        tv.turnOff();
    }
}