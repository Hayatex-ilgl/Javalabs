package com.mycompany.lab3;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;

public class Car implements Vehicle,Cloneable{

    private String brand;
    private Model[] models;

    public Car() throws DuplicateModelNameException {
        this("Unknown", 2);
    }

    public Car(String brand, int size)
            throws DuplicateModelNameException {

        this.brand = brand;
        this.models = new Model[size];

        for (int i = 0; i < size; i++) {
            String name = "Model" + (i + 1);
            double price = 15000 + i * 3000;

            models[i] = new Model(name, price);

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
    
    private class Model implements Serializable {

        private String name;
        private double price;

        public Model(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }

    private Model findModel(String name) {
        for (Model model : models) {
            if (model.getName().equals(name)) {
                return model;
            }
        }

        return null;
    }
    
    @Override
    public void setModelName(String oldName, String newName) 
            throws NoSuchModelNameException, DuplicateModelNameException {
        
        Model targetModel = null;
        
        for(Model model : models){
            
            if(model.getName().equals(oldName)){
                targetModel = model;
            }
            
            if(model.getName().equals(newName)){
                throw new DuplicateModelNameException(
                    "Модель с названием " + newName + " уже существует");
            }
        }
        
        if(targetModel == null){
            throw new NoSuchModelNameException(
                    "Модель с названием " + oldName + " не существует");
        }
        
        targetModel.setName(newName);
    }

    @Override
    public String[] getModelNames() {

        String[] names = new String[models.length];

        for (int i = 0; i < models.length; i++) {
            names[i] = models[i].getName();
        }

        return names;
    }

    @Override
    public double getModelPrice(String name)
            throws NoSuchModelNameException {

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель " + name + " не существует"
            );
        }

        return model.getPrice();
    }

    @Override
    public void setModelPrice(String name, double price)
            throws NoSuchModelNameException {

        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(
                    "Цена не может быть отрицательной"
            );
        }

        Model model = findModel(name);

        if (model == null) {
            throw new NoSuchModelNameException(
                    "Модель с названием " + name + " не существует"
            );
        }

        model.setPrice(price);
    }

    @Override
    public double[] getModelPrices() {

        double[] prices = new double[models.length];

        for (int i = 0; i < models.length; i++) {
            prices[i] = models[i].getPrice();
        }

        return prices;
    }

    @Override
    public void addModel(String name, double price)
            throws DuplicateModelNameException {

        if (price < 0) {
            throw new ModelPriceOutOfBoundsException(
                    "Цена модели не может быть отрицательной"
            );
        }

        if (findModel(name) != null) {
            throw new DuplicateModelNameException(
                    "Модель с названием " + name + " уже существует"
            );
        }

        models = Arrays.copyOf(models, models.length + 1);

        models[models.length - 1] = new Model(name, price);
    }

    @Override
    public void removeModel(String name)
            throws NoSuchModelNameException {

        int index = -1;

        for (int i = 0; i < models.length; i++) {

            if (models[i].getName().equals(name)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            throw new NoSuchModelNameException("Модель с названием " + name + " не существует");
        }

        Model[] newModels = Arrays.copyOf(models, models.length - 1);
        if (index < models.length - 1) {

            System.arraycopy(
                    models, 
                    index + 1, 
                    newModels,
                    index, 
                    models.length - index - 1
            );
        }

        models = newModels;
    }

    @Override
    public int getSize() {
        return models.length;
    }
    @Override 
    public String toString() {
        String[] names =  getModelNames();
        double[] prices = getModelPrices();
        StringBuffer sb= new StringBuffer();
        sb.append("Автомобиль: ").append(brand).append("\n").append("Количество моделей: ").append(getSize());
        for(int i=0; i<getSize(); i++){
            sb.append("\n").append("Модель: ").append(names[i]).append(", Цена: ").append(prices[i]);
        }
        
        return sb.toString();        
    }
    @Override 
public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vehicle)) {
            return false;
        }
        Vehicle ob = (Vehicle) obj;
        return Objects.equals(getBrand(), ob.getBrand()) && Arrays.equals(getModelNames(), ob.getModelNames()) && Arrays.equals(getModelPrices(), ob.getModelPrices());
    }
    @Override
public int hashCode() {
    int result = Objects.hashCode(getBrand());
    result = 31 * result + Arrays.hashCode(getModelNames());
    result = 31 * result + Arrays.hashCode(getModelPrices());
    return result;
}
@Override
public Car clone() {
    try {
        Car copy = (Car) super.clone();

        copy.models = new Model[models.length];

        for (int i = 0; i < models.length; i++) {
            copy.models[i] = copy.new Model(
                    models[i].getName(),
                    models[i].getPrice()
            );
        }

        return copy;
    } catch (CloneNotSupportedException e) {
        throw new AssertionError(e);
    }
}
}