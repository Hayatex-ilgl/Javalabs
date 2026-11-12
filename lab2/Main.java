public class Main {

    public static void main(String[] args) {

        try {
            Interface car = new Car("Toyota", 2);
            Interface moto = new Motorcycle("Yamaha", 2);

            car.setBrand("Lexus");
            car.addModel("Camry", 5000);
            car.setModelPrice("Camry", 6000);
            car.setModelName("Camry", "Camry 3.5");
            car.removeModel("Camry 3.5");

            moto.setBrand("Velodrin");
            moto.addModel("Tishina", 8000);
            moto.setModelPrice("Tishina", 9000);
            moto.setModelName("Tishina", "TishinaRs");
            moto.removeModel("TishinaRs");

            VehicleTools.printAllModels(car);
            VehicleTools.printAllPrices(car);
            System.out.println(VehicleTools.averagePrice(car));

            VehicleTools.printAllModels(moto);
            VehicleTools.printAllPrices(moto);
            System.out.println(VehicleTools.averagePrice(moto));

        } catch (NoSuchModelNameException e) {
            System.out.println(e.getMessage());
        } catch (DuplicateModelNameException e) {
            System.out.println(e.getMessage());
        } catch (ModelPriceOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }

        try {
            Interface car = new Car("Toyota", 2);
            car.getModelPrice("НетТакой");
        } catch (NoSuchModelNameException e) {
            System.out.println(e.getMessage());
        }

        try {
            Interface car = new Car("Toyota", 1);
            car.addModel("Модель1", 10000);
        } catch (DuplicateModelNameException e) {
            System.out.println(e.getMessage());
        }

        try {
            Interface car = new Car("Toyota", 1);
            car.setModelPrice("Модель1", -100);
        } catch (NoSuchModelNameException e) {
            System.out.println(e.getMessage());
        } catch (ModelPriceOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }
}
