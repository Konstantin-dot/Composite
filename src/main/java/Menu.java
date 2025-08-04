import java.util.ArrayList;
import java.util.List;

public class Menu implements MenuComponent {
    private final String name;
    private final List<MenuComponent> children = new ArrayList<>();

    public Menu(String name) {
        this.name = name;
    }

    public void add(MenuComponent component) {
        children.add(component);
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + name);
        for (MenuComponent child : children) {
            child.print(indent + "  ");
        }
    }

    @Override
    public int countItems() {
        int count = 0;
        for (MenuComponent child : children) {
            count += child.countItems();
        }
        return count;
    }
}
