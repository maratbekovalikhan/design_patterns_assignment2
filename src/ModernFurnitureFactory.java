public class ModernFurnitureFactory implements AbstractFurnitureFactory {
    @Override
    public Furniture createChair() {
        return new ModernChair();
    }

    @Override
    public Furniture createTable() {
        return new ModernTable();
    }
}
