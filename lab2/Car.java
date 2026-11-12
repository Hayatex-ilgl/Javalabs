import java.util.Arrays;

public class Car implements Interface {

    private String brand;
    private Model[] models;

    public Car(String brand, int modelCount) {
        this.brand = brand;
        this.models = new Model[modelCount];
        for (int i = 0; i < modelCount; i++) {
            models[i] = new Model("Модель" + (i + 1), 10000 + i * 1000);
        }
    }

    private class Model {
        String name;
        double price;

        Model(String name, double price) {
            this.name = name;
            this.price = price;
        }
    }

    @Override
    public String getBrand() {
        return brand;
    }

    @Override
    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public String[] getAllModelNames() {
        String[] names = new String[models.length];
        for (int i = 0; i < models.length; i++) {
            names[i] = models[i].name;
        }
        return names;
    }

    @Override
    public double getModelPrice(String modelName) throws NoSuchModelNameException {
        for (Model m : models) {
            if (m.name.equals(modelName)) {
                return m.price;
            }
        }
        throw new NoSuchModelNameException(modelName);
    }

    @Override
    public void setModelPrice(String modelName, double price)
            throws NoSuchModelNameException {
        if (price <= 0) {
            throw new ModelPriceOutOfBoundsException(price);
        }
        for (Model m : models) {
            if (m.name.equals(modelName)) {
                m.price = price;
                return;
            }
        }
        throw new NoSuchModelNameException(modelName);
    }

    @Override
    public void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException {
        int foundIndex = -1;
        for (int i = 0; i < models.length; i++) {
            if (models[i].name.equals(oldName)) {
                foundIndex = i;
            } else if (models[i].name.equals(newName)) {
                throw new DuplicateModelNameException(newName);
            }
        }
        if (foundIndex == -1) {
            throw new NoSuchModelNameException(oldName);
        }
        models[foundIndex].name = newName;
    }

    @Override
    public double[] getAllModelPrices() {
        double[] prices = new double[models.length];
        for (int i = 0; i < models.length; i++) {
            prices[i] = models[i].price;
        }
        return prices;
    }

    @Override
    public void addModel(String modelName, double price)
            throws DuplicateModelNameException {
        if (price <= 0) {
            throw new ModelPriceOutOfBoundsException(price);
        }
        for (Model m : models) {
            if (m.name.equals(modelName)) {
                throw new DuplicateModelNameException(modelName);
            }
        }
        models = Arrays.copyOf(models, models.length + 1);
        models[models.length - 1] = new Model(modelName, price);
    }

@Override
public void removeModel(String modelName) throws NoSuchModelNameException {
    int index = -1;
    for (int i = 0; i < models.length; i++) {
        if (models[i].name.equals(modelName)) {
            index = i;
            break;
        }
    }
    if (index == -1) {
        throw new NoSuchModelNameException(modelName);
    }

    System.arraycopy(models, index + 1, models, index, models.length - index - 1);
    models = Arrays.copyOf(models, models.length - 1);
}

    @Override
    public int getModelCount() {
        return models.length;
    }
}