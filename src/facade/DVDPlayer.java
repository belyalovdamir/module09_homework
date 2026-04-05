package facade;
public class DVDPlayer {
    public void play(String movie) {
        System.out.println("DVD воспроизводит фильм: " + movie);
    }
    public void pause() {
        System.out.println("DVD на паузе");
    }
    public void stop() {
        System.out.println("DVD остановлен");
    }
}