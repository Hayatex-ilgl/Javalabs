package com.mycompany.lab4;

import java.util.Arrays;
import java.util.Objects;

// Общая часть всех транспортных средств: методы из класса Object
// реализованы здесь один раз, Car и Motorcycle наследуют их.
// Своё у каждого класса остаётся только клонирование (внутренности
// у них разные) и название для toString.
public abstract class AbstractVehicle implements Vehicle {

    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof Vehicle)) {
            return false;
        }

        Vehicle other = (Vehicle) obj;

        if (!Objects.equals(getBrand(), other.getBrand())) {
            return false;
        }

        return Arrays.equals(getModelNames(), other.getModelNames())
                && Arrays.equals(getModelPrices(), other.getModelPrices());
    }

    @Override
    public int hashCode() {

        int result = Objects.hashCode(getBrand());

        String[] names = getModelNames();
        double[] prices = getModelPrices();

        for (int i = 0; i < names.length; i++) {

            result = 31 * result + names[i].hashCode();

            long priceBits = Double.doubleToLongBits(prices[i]);
            result = 31 * result + (int) (priceBits ^ (priceBits >>> 32));
        }

        return result;
    }

    @Override
    public String toString() {

        StringBuffer buffer = new StringBuffer();

        buffer.append(getTitle()).append(" \"").append(getBrand()).append("\"");
        buffer.append(", моделей: ").append(getSize()).append("\n");

        String[] names = getModelNames();
        double[] prices = getModelPrices();

        for (int i = 0; i < names.length; i++) {
            buffer.append("Модель: ").append(names[i]);
            buffer.append(", цена: ").append(prices[i]).append("\n");
        }

        return buffer.toString();
    }

    // базовый класс не знает, машина это или мотоцикл,
    // поэтому слово для toString даёт сам класс
    protected abstract String getTitle();
}