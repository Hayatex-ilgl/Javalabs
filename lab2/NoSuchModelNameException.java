public class NoSuchModelNameException extends Exception {
    public NoSuchModelNameException(String modelName) {
        super("Модель с именем \"" + modelName + "\" не найдена");
    }
}