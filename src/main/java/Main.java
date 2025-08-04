public class Main {
    public static void main(String[] args) {
        Menu fileMenu = new Menu("File");
        fileMenu.add(new MenuItem("New", 0));
        fileMenu.add(new MenuItem("Open", 0));
        fileMenu.add(new MenuItem("Exit", 0));

        Menu editMenu = new Menu("Edit");
        editMenu.add(new MenuItem("Copy", 0));
        editMenu.add(new MenuItem("Paste", 0));

        Menu mainMenu = new Menu("Main Menu");
        mainMenu.add(fileMenu);
        mainMenu.add(editMenu);

        // Печать всего меню
        mainMenu.print("");

        // Подсчет всех пунктов
        System.out.println("The total number of menu items: " + mainMenu.countItems());
    }
}
