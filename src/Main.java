public class Main {
    public static void main(String[] args) {
        // 1. Factory Method
        Furniture chair = ChairFactory.createChair();
        chair.create();

        Furniture table = TableFactory.createTable();
        table.create();

        System.out.println("------------------");

        // 2. Abstract Factory - Modern Style
        AbstractFurnitureFactory modernFactory = new ModernFurnitureFactory();
        Furniture modernChair = modernFactory.createChair();
        Furniture modernTable = modernFactory.createTable();
        modernChair.create();
        modernTable.create();

        System.out.println("------------------");

        // 3. Abstract Factory - Classic Style
        AbstractFurnitureFactory classicFactory = new ClassicFurnitureFactory();
        Furniture classicChair = classicFactory.createChair();
        Furniture classicTable = classicFactory.createTable();
        classicChair.create();
        classicTable.create();
    }
}
