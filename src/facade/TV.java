package facade;
public class TV {
    public void turnOn() {
        System.out.println("Телевизор включен");
    }
    public void turnOff() {
        System.out.println("Телевизор выключен");
    }
    public void setChannel(int channel) {
        System.out.println("Телевизор переключен на канал: " + channel);
    }
    public void setInput(String input) {
        System.out.println("Телевизор переключен на вход: " + input);
    }
}