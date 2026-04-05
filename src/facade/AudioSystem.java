package facade;
public class AudioSystem {
    private int volume = 10;
    public void turnOn() {
        System.out.println("Аудиосистема включена");
    }
    public void turnOff() {
        System.out.println("Аудиосистема выключена");
    }
    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("Громкость установлена: " + this.volume);
    }
}