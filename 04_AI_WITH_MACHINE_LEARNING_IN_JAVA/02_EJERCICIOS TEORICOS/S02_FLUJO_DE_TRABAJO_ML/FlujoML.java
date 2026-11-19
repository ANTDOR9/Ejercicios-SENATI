// S02 - Flujo de trabajo de ML con un modelo muy simple (un umbral)
// Problema: predecir si un alumno aprueba (1) segun sus horas de estudio.
// Compilar: javac FlujoML.java   Ejecutar: java FlujoML
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class FlujoML {

    // Paso 4 - Modelo: aprueba si horas >= umbral
    static int predecir(double horas, double umbral) {
        return horas >= umbral ? 1 : 0;
    }

    static double accuracy(List<double[]> datos, double umbral) {
        int aciertos = 0;
        for (double[] d : datos) {
            if (predecir(d[0], umbral) == (int) d[1]) aciertos++;
        }
        return (double) aciertos / datos.size();
    }

    public static void main(String[] args) {
        // Pasos 1 y 2 - Definir el problema y recolectar datos {horas, aprueba}
        double[][] crudos = {
            {1, 0}, {2, 0}, {2.5, 0}, {3, 0}, {3.5, 0}, {4, 0}, {4.5, 1}, {5, 0},
            {5.5, 1}, {6, 1}, {6.5, 1}, {7, 1}, {8, 1}, {9, 1}, {10, 1}, {-3, 1}, {12, 1}, {1.5, 0}
        };

        // Paso 3 - Preparar: eliminar valores irreales (horas negativas)
        List<double[]> datos = new ArrayList<>();
        for (double[] d : crudos) {
            if (d[0] >= 0) datos.add(d);
        }
        System.out.println("Datos validos: " + datos.size() + " de " + crudos.length);

        // Paso 3b - Dividir: 70% entrenamiento, 15% validacion, 15% prueba
        Collections.shuffle(datos, new Random(42));
        int nTrain = (int) (datos.size() * 0.70);
        int nVal = (int) (datos.size() * 0.15);
        List<double[]> train = datos.subList(0, nTrain);
        List<double[]> val = datos.subList(nTrain, nTrain + nVal);
        List<double[]> test = datos.subList(nTrain + nVal, datos.size());
        System.out.println("Train: " + train.size() + "  Validacion: " + val.size() + "  Prueba: " + test.size());

        // Paso 5 - Entrenar: probar umbrales y quedarse con el mejor en train
        double mejorUmbral = 0, mejorAcc = -1;
        for (double u = 0; u <= 12; u += 0.5) {
            double acc = accuracy(train, u);
            if (acc > mejorAcc) {
                mejorAcc = acc;
                mejorUmbral = u;
            }
        }
        System.out.println("Mejor umbral: " + mejorUmbral + " horas (accuracy train = " + mejorAcc + ")");

        // Paso 6 - Evaluar con datos que el modelo no vio
        System.out.println("Accuracy validacion: " + accuracy(val, mejorUmbral));
        System.out.println("Accuracy prueba:     " + accuracy(test, mejorUmbral));

        // Paso 7 - Usar el modelo con un caso nuevo
        double nuevo = 5.8;
        System.out.println("Alumno con " + nuevo + " h -> " + (predecir(nuevo, mejorUmbral) == 1 ? "aprueba" : "desaprueba"));
    }
}
