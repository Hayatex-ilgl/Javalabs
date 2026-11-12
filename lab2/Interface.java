public interface Interface {
    String getBrand();
    void setBrand(String brand);
    String[] getAllModelNames();
    double getModelPrice(String modelName) throws NoSuchModelNameException;
    void setModelPrice(String modelName, double price)
            throws NoSuchModelNameException, ModelPriceOutOfBoundsException;
    void setModelName(String oldName, String newName)
            throws NoSuchModelNameException, DuplicateModelNameException;
    double[] getAllModelPrices();
    void addModel(String modelName, double price)
            throws DuplicateModelNameException, ModelPriceOutOfBoundsException;
    void removeModel(String modelName) throws NoSuchModelNameException;
    int getModelCount();
}