package LOGICA;

import java.io.File;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import DATOS.AccesoDB;
import weka.core.Attribute;
import weka.core.DenseInstance;
import weka.core.Instance;
import weka.core.Instances;
import weka.core.converters.ArffSaver;

public class DataSetUtil {

    //Implementación 2: Construcción de nuestro DataSet
    public void generarDataSet() throws SQLException, IOException {
        //definimos el esqueleto de nuestro dataset
        ResultSet rs = AccesoDB.cargarRs();
        ArrayList<Attribute> atributos = new ArrayList<Attribute>();
        atributos.add(new Attribute("edad"));
        atributos.add(new Attribute("asistencia"));
        atributos.add(new Attribute("promedio"));

        ArrayList<String> conducta = new ArrayList<String>();
        conducta.add("buena");
        conducta.add("regular");
        conducta.add("mala");
        atributos.add(new Attribute("conducta", conducta));

        ArrayList<String> apoyo_familiar = new ArrayList<String>();
        apoyo_familiar.add("si");
        apoyo_familiar.add("no");
        atributos.add(new Attribute("apoyo_familiar", apoyo_familiar));

        ArrayList<String> abandono = new ArrayList<String>();
        abandono.add("si");
        abandono.add("no");
        atributos.add(new Attribute("abandono", abandono));

        //DEFINICIÓN DEL CONJUNTO DE FILAS (REGISTROS)
        Instances data = new Instances("riesgo", atributos, 0);
        //Establecemos nuestro TARGET (Variable Objetivo)
        data.setClassIndex(data.numAttributes() - 1);

        //RECORRIDO Y SETTEADO DE REGISTROS DEL RESULTSET A NUESTRO DATASET
        while (rs.next()) { //MIENTRAS EL RS ENCUENTRE UNA FILA
            Instance fila = new DenseInstance(data.numAttributes());
            fila.setDataset(data);
            fila.setValue(atributos.get(0), rs.getInt("edad"));
            fila.setValue(atributos.get(1), rs.getInt("asistencia"));
            fila.setValue(atributos.get(2), rs.getDouble("promedio"));
            fila.setValue(atributos.get(3), rs.getString("conducta"));
            fila.setValue(atributos.get(4), rs.getString("apoyo_familiar"));
            fila.setValue(atributos.get(5), rs.getString("abandono"));
            data.add(fila);
        }

        //creación del archivo
        ArffSaver saver = new ArffSaver();
        saver.setInstances(data);
        saver.setFile(new File("data.arff"));
        saver.writeBatch();
    }
}
	
    /*public static void probarAcceso() throws SQLException {
        ResultSet rs = AccesoDB.cargarRs();
        while (rs.next()) {
            System.out.println(rs.getInt("edad")
                    + " " + rs.getInt("asistencia")
                    + " " + rs.getDouble("promedio")
                    + " " + rs.getString("conducta")
                    + " " + rs.getString("apoyo_familiar")
                    + " " + rs.getString("abandono"));
        }
    }

    public static void main(String[] args) throws SQLException {
        probarAcceso();
    } */
	
