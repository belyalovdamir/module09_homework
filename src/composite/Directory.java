package composite;
import java.util.ArrayList;
import java.util.List;
public class Directory extends FileSystemComponent {
    private List<FileSystemComponent> components = new ArrayList<>();
    public Directory(String name) {
        super(name);
    }
    public void add(FileSystemComponent component) {
        if (component == null) {
            System.out.println("Нельзя добавить null в папку " + name);
            return;
        }
        if (components.contains(component)) {
            System.out.println("Компонент уже существует в папке " + name + ": " + component.name);
            return;
        }
        components.add(component);
        System.out.println("Добавлен компонент '" + component.name + "' в папку '" + name + "'");
    }
    public void remove(FileSystemComponent component) {
        if (component == null) {
            System.out.println("Нельзя удалить null из папки " + name);
            return;
        }
        if (!components.contains(component)) {
            System.out.println("Компонент не найден в папке " + name + ": " + component.name);
            return;
        }
        components.remove(component);
        System.out.println("Удален компонент '" + component.name + "' из папки '" + name + "'");
    }
    @Override
    public void display() {
        System.out.println("Папка: " + name);

        for (FileSystemComponent component : components) {
            component.display();
        }
    }
    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemComponent component : components) {
            totalSize += component.getSize();
        }
        return totalSize;
    }
}