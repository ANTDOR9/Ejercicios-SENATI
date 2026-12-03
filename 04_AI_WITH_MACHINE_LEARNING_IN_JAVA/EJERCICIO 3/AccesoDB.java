package DATOS;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccesoDB {
    public static ResultSet cargarRs() throws SQLException {
        //1 preparamos la conexion a nuestra DB
        String cadenaProdu = "jdbc:sqlserver://colegiogsus.mssql.somee.com; "
                + "DataBase= colegiogsus; "
                + "User= gsus2022_SQLLogin_1; "
                + "Password=k1g7yn8m87; TrustServerCertificate=True ";
        Connection cn = DriverManager.getConnection(cadenaProdu);
        //2 Precompilamos la query
        PreparedStatement ps = cn.prepareStatement(
                "select edad, asistencia, promedio, conducta, apoyo_familiar, abandono "
                + "from estudiantes_riesgo");
        //3 Ejecutamos la consulta
        ResultSet rs = ps.executeQuery();
        return rs;
    }
}