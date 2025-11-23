package practice.hospital;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

import static java.math.RoundingMode.UP;

public class Hospital {

    public static float[] generatePatientsTemperatures(int patientsCount) {
        float[] temps = new float[patientsCount];

        for (int i = 0; i < patientsCount; i++) {
            temps[i] = 32 + (float) Math.random() * 8;
        }
        return temps;
    }

    public static String getReport(float[] temperatureData) {
        /*
        TODO: Напишите код, который выводит среднюю температуру по больнице,количество здоровых пациентов,
            а также температуры всех пациентов.
            Округлите среднюю температуру с помощью Math.round до 2 знаков после запятой,
            а температуры каждого пациента до 1 знака после запятой
        */

        StringBuilder tempsList =  new StringBuilder();
        float sum = 0;
        int healthyCount = 0;

        for (int i = 0; i < temperatureData.length; i++) {
            float t = temperatureData[i];
            float roundedTemp = Math.round(t * 10)/ 10f;


            tempsList.append(roundedTemp).append(" ");
            sum += roundedTemp;

            if (roundedTemp >= 36.2 && roundedTemp <= 36.9) {
                healthyCount++;
            }
        }

        float avg = sum / temperatureData.length;
        float roundedAvg = Math.round(avg * 100)/ 100f;

        return "Температуры пациентов: " + tempsList + "\nСредняя температура: " +
                roundedAvg + "\nКоличество здоровых: " + healthyCount;
    }
}
