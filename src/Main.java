import facade.*;
import composite.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== FACADE =====");
        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(tv, audio, dvd, console);
        homeTheater.watchMovie("Челвоек паук");
        System.out.println();
        homeTheater.setVolume(15);
        System.out.println();
        homeTheater.playGame("Dota2");
        System.out.println();
        homeTheater.listenToMusic();
        System.out.println();
        homeTheater.turnOffSystem();
        System.out.println("\n===== COMPOSITE =====");
        Directory root = new Directory("Root");
        Directory documents = new Directory("Documents");
        Directory images = new Directory("Images");
        Directory projects = new Directory("Projects");
        MyFile file1 = new MyFile("resume.docx", 120);
        MyFile file2 = new MyFile("photo.jpg", 2500);
        MyFile file3 = new MyFile("project.zip", 5400);
        MyFile file4 = new MyFile("notes.txt", 80);
        documents.add(file1);
        documents.add(file4);
        images.add(file2);
        projects.add(file3);
        root.add(documents);
        root.add(images);
        root.add(projects);
        root.display();
        System.out.println("\nОбщий размер Root: " + root.getSize() + " KB");
        System.out.println("\nУдаляем notes.txt из Documents...");
        documents.remove(file4);
        root.display();
        System.out.println("\nНовый общий размер Root: " + root.getSize() + " KB");
    }
}