package practice.hospital;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.Arrays;

import static java.math.RoundingMode.UP;

public class Hospital {

    public static float[] generatePatientsTemperatures(int patientsCount) {
        int maxTemperature = 40;
        int minTemperature = 32;

        float[] temperatures = new float[patientsCount];
        for (int i = 0; i < patientsCount; i++) {
            temperatures[i] = (float) Math.random()*(maxTemperature-minTemperature)+minTemperature;
        }
        return temperatures;
    }

    public static String getReport(float[] temperatureData) {
        /*
        TODO: Напишите код, который выводит среднюю температуру по больнице,количество здоровых пациентов,
            а также температуры всех пациентов.
            Округлите среднюю температуру с помощью Math.round до 2 знаков после запятой,
            а температуры каждого пациента до 1 знака после запятой
        */
        for (int i = 0; i < temperatureData.length; i++) {
            temperatureData[i] = Math.round(temperatureData[i] * 10)/10f;
        }

        StringBuilder temperaturesSb = new StringBuilder();
        for (int i = 0; i < temperatureData.length; i++) {
            temperaturesSb.append(temperatureData[i]);
            if (i < temperatureData.length - 1) {
                temperaturesSb.append(" ");
            }
        }
            String temperatures = temperaturesSb.toString();

        float sum = 0;
        int healthyPatients = 1;

        for (int i = 0; i < temperatureData.length; i++) {
            sum = sum + temperatureData[i];
            if (temperatureData[i] >= 36.2 && temperatureData[i] <= 36.9 ) {
                healthyPatients++;
            }
        }
        sum = sum / temperatureData.length;
        float arithmeticMean = sum;
        arithmeticMean = Math.round(arithmeticMean * 100)/100f;




        String report =
                "Температуры пациентов: " + temperatures +
                        "\nСредняя температура: " + arithmeticMean +
                        "\nКоличество здоровых: " + healthyPatients;

        return report;
    }
}
