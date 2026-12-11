<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="weka.core.Instances" %>
<%@ page import="weka.core.converters.ConverterUtils.DataSource" %>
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
        String ruta = application.getRealPath("/wine.arff");
        Instances wine = DataSource.read(ruta);   // antes decía "iris"
        out.print("Cantidad de columnas: " + wine.numAttributes());
        out.print("<br>");
        out.print("Cantidad de registros: " + wine.numInstances());
    %>
</body>
</html>
