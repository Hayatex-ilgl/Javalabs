import java.util.Date;

public class Motorcycle implements Interface {

    private String brand;
    private int size = 0;
    private Model head;
    private long lastModified;

    {
        lastModified = new Date().getTime();
        head = new Model();
        head.next = head;
        head.prev = head;
    }

    public Motorcycle(String brand, int modelCount) {
        this.brand = brand;
        for (int i = 0; i < modelCount; i++) {
            addModelInternal("Модель" + (i + 1), 10000 + i * 1000);
        }
    }

    private class Model {
        String name = null;
        double price = Double.NaN;
        Model prev = null;
        Model next = null;
    }

    private void addModelInternal(String name, double price) {
        Model newModel = new Model();
        newModel.name = name;
        newModel.price = price;
        newModel.next = head;
        newModel.prev = head.prev;
        head.prev.next = newModel;
        head.prev = newModel;
        size++;
        lastModified = new Date().getTime();
    }

    @Override
    public String getBrand() {
        return brand;
    }

    @Override
    public void setBrand(String brand) {
        this.brand = brand;
        lastModified = new Date().getTime();
    }

    @Override
    public String[] getAllModelNames() {
        String[] names = new String[size];
        Model current = head.next;
        int i = 0;
        while (current != head) {
            names[i++] = current.name;
            current = current.next;
        }
        return names;
    }

    @Override
    public double getModelPrice(String modelName) throws NoSuchModelNameException {
        Model current = head.next;
        while (current != head) {
            if (current.name.equals(modelName)) {
                return current.price;
            }
            current = current.next;
        }
        throw new NoSuchModelNameException(modelName);
    }

    @Override
    public void setModelPrice(String modelName, double price)
            throws NoSuchModelNameException {
        if (price <= 0) {
            throw new ModelPriceOutOfBoundsException(price);
        }
        Model current = head.next;
        while (current != head) {
            if (current.name.equals(modelName)) {
                current.price = price;
                lastModified = new Date().getTime();
                return;
            }
            current = current.next;
        }
        throw new NoSuchModelNameException(modelName);
    }

    @Override
    public void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException {
        Model target = null;
        Model current = head.next;
        while (current != head) {
            if (current.name.equals(newName)) {
                throw new DuplicateModelNameException(newName);
            }
            if (current.name.equals(oldName)) {
                target = current;
            }
            current = current.next;
        }
        if (target == null) {
            throw new NoSuchModelNameException(oldName);
        }
        target.name = newName;
        lastModified = new Date().getTime();
    }

    @Override
    public double[] getAllModelPrices() {
        double[] prices = new double[size];
        Model current = head.next;
        int i = 0;
        while (current != head) {
            prices[i++] = current.price;
            current = current.next;
        }
        return prices;
    }

    @Override
    public void addModel(String modelName, double price)
            throws DuplicateModelNameException {
        if (price <= 0) {
            throw new ModelPriceOutOfBoundsException(price);
        }
        Model current = head.next;
        while (current != head) {
            if (current.name.equals(modelName)) {
                throw new DuplicateModelNameException(modelName);
            }
            current = current.next;
        }
        addModelInternal(modelName, price);
    }

    @Override
    public void removeModel(String modelName) throws NoSuchModelNameException {
        Model current = head.next;
        while (current != head) {
            if (current.name.equals(modelName)) {
                current.prev.next = current.next;
                current.next.prev = current.prev;
                size--;
                lastModified = new Date().getTime();
                return;
            }
            current = current.next;
        }
        throw new NoSuchModelNameException(modelName);
    }

    @Override
    public int getModelCount() {
        return size;
    }
}