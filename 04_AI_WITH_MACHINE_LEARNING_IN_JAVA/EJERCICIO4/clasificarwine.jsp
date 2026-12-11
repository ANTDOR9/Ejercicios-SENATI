<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="weka.core.converters.ConverterUtils.DataSource"%>
<%@page import="weka.core.Instances"%>
<%@page import="weka.core.Instance"%>
<%@page import="weka.core.DenseInstance"%>
<%@page import="weka.classifiers.Classifier"%>
<%@page import="weka.classifiers.trees.J48"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Clasificar vino</title>
</head>
<body>
    <h1>Clasificar vino</h1>
    <hr>
    <%
        // leer el dataset y decir que la clase es la última columna
        String ruta= application.getRealPath("/wine.arff");
        Instances wine= DataSource.read(ruta);
        int claseIdx = wine.numAttributes() - 1;
        wine.setClassIndex(claseIdx);

        // entrenar el árbol J48 con todos los vinos
        Classifier model= new J48();
        model.buildClassifier(wine);

        // nueva muestra vacía con la misma estructura del dataset
        Instance muestra= new DenseInstance(wine.numAttributes());
        muestra.setDataset(wine);
    %>
    <h2>Muestra seleccionada</h2>
    <ul>
    <%
        // leer a0..a12 que llegan por la URL (todo menos la clase)
        for(int j=0; j<claseIdx; j++){
            double valor = Double.parseDouble(request.getParameter("a" + j));
            muestra.setValue(j, valor);
    %>
        <li><%=wine.attribute(j).name() %> = <%=valor %></li>
    <%  } %>
    </ul>
    <hr>
    <%
        double indice=model.classifyInstance(muestra);
        String clase= wine.classAttribute().value((int) indice);
    %>
    <h2>Clasificación de la muestra: <%=clase %></h2>
    <pre><%=model %></pre>
    <p><a href="ejercicio1.jsp">Volver</a></p>
</body>
</html>
