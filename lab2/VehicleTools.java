public class VehicleTools {

    public static double averagePrice(Interface vehicle) {
        double[] prices = vehicle.getAllModelPrices();
        if (prices.length == 0) {
            return 0;
        }
        double sum = 0;
        for (double p : prices) {
            sum += p;
        }
        return sum / prices.length;
    }

    public static void printAllModels(Interface vehicle) {
        String[] names = vehicle.getAllModelNames();
        for (String name : names) {
            System.out.println(name);
        }
    }

    public static void printAllPrices(Interface vehicle) {
        double[] prices = vehicle.getAllModelPrices();
        for (double price : prices) {
            System.out.println(price);
        }
    }
}