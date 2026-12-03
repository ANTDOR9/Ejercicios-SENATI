package PRESENTACION;

import LOGICA.DataSetUtil;
import weka.classifiers.Classifier;
import weka.classifiers.trees.J48;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ConverterUtils.DataSource;

public class Clasificador001 {
    public static void main(String[] args) throws Exception {
        DataSetUtil util = new DataSetUtil();
        util.generarDataSet();
        System.out.println("DATASET GENERADO CORRECTAMENTE!!!");

        Instances data = DataSource.read("data.arff");      // lectura del dataset
        data.setClassIndex(data.numAttributes() - 1);       // columna target

        Classifier model = new J48();                        // árbol C4.5
        model.buildClassifier(data);                         // entrenamiento

        Instance muestra = new DenseInstance(data.numAttributes());
        muestra.setDataset(data);
        muestra.setValue(1, 90);        // asistencia
        muestra.setValue(2, 9999.0);      // nota
        muestra.setValue(3, "mala");   // conducta
        muestra.setValue(4, "no");      // apoyo_familiar

        double indice = model.classifyInstance(muestra);     // predicción de nuestra muestra previa
        String clase = data.classAttribute().value((int) indice);
        System.out.println("Abandona la clase?: " + clase);
        System.out.println(model);
    }
}