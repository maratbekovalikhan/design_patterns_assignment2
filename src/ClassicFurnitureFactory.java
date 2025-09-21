public class ClassicFurnitureFactory implements AbstractFurnitureFactory {
    @Override
    public Furniture createChair() {
        return new ClassicChair();
    }

    @Override
    public Furniture createTable() {
        return new ClassicTable();
    }
}
