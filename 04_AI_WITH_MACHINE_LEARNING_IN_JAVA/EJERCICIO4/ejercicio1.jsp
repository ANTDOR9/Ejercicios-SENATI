<%@page import="weka.core.converters.ConverterUtils.DataSource"%>
<%@page import="weka.core.Instances"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Análisis WINE</title>
</head>
<body>
    <h1>Análisis WINE</h1>
    <hr>
    <%
        String ruta= application.getRealPath("/wine.arff");
        Instances wine= DataSource.read(ruta);
        // la clase (class_1, class_2, class_3) es la última columna
        int claseIdx = wine.numAttributes() - 1;
        out.print("Cantidad de columnas: " + wine.numAttributes());
        out.print("<br>");
        out.print("Cantidad de registros: " + wine.numInstances());
    %>
    <table border="1">
    <!-- INICIO DE LA ITERACION DE ATRIBUTOS -->
        <tr>
            <%for(int i=0; i<wine.numAttributes();i++){ %>
            <th> <%=wine.attribute(i).name() %> </th>
            <%}%>
            <th>clasificar vinos</th>
        </tr>
    <!-- FIN DE LA ITERACION DE ATRIBUTOS -->

    <!-- INICIO DE LA ITERACION DE REGISTROS -->
        <%for(int i=0; i<wine.numInstances();i++){
            // armamos el enlace con los 13 valores: a0, a1, ... a12
            String enlace = "clasificarwine.jsp?";
        %>
        <tr>
            <%for(int j=0; j<wine.numAttributes();j++){
                if(j == claseIdx){ %>
                <td> <%=wine.instance(i).stringValue(j) %></td>
            <%  } else {
                    enlace += "a" + j + "=" + wine.instance(i).value(j) + "&"; %>
                <td> <%=wine.instance(i).value(j) %></td>
            <%  }
              } %>
            <td><a href="<%=enlace %>">Clasificar vino</a></td>
        </tr>
        <%}%>
    <!-- FIN DE LA ITERACION DE REGISTROS -->
    </table>
</body>
</html>
