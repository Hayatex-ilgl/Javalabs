package com.mycompany.lab4;
import java.io.Serializable;
import java.util.Arrays;

public class Car implements Vehicle, Cloneable {

    private String brand;
    private Model[] models;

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
    
    // static, чтобы модель не хранила ссылку на внешний объект:
    // тогда клонирование и сериализация не тянут лишнее
    private static class Model implements Serializable {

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

    // ==== лабораторная работа №4: методы из класса Object ====

    @Override
    public boolean equals(Object obj) {

        return obj instanceof Vehicle
                && VehicleUtils.vehiclesEqual(this, (Vehicle) obj);
    }

    @Override
    public int hashCode() {

        return VehicleUtils.vehicleHashCode(this);
    }

    @Override
    public String toString() {

        return VehicleUtils.vehicleToString(this, "Автомобиль");
    }

    @Override
    public Object clone() throws CloneNotSupportedException {

        Car copy = (Car) super.clone();

        // массив моделей копируем заново, чтобы у клона были свои модели
        copy.models = new Model[models.length];

        for (int i = 0; i < models.length; i++) {
            copy.models[i] = new Model(models[i].getName(), models[i].getPrice());
        }

        return copy;
    }
}