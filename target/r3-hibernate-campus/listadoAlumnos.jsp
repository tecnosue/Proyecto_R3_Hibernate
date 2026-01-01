<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ taglib
prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
  <head>
    <meta charset="UTF-8" />
    <title>R3 - Listado de Alumnos DAM</title>
    <style>
      body {
        font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
        background: #f5f7fa;
        margin: 0;
        padding: 20px;
      }
      header {
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
        padding: 2rem;
        border-radius: 12px;
        margin-bottom: 2rem;
      }
      h1 {
        margin: 0;
        font-size: 2rem;
      }
      table {
        width: 100%;
        background: white;
        border-collapse: collapse;
        box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        border-radius: 12px;
        overflow: hidden;
      }
      th {
        background: #1a202c;
        color: white;
        padding: 1rem;
        text-align: left;
        text-transform: uppercase;
        font-size: 0.8rem;
      }
      td {
        padding: 1rem;
        border-bottom: 1px solid #e2e8f0;
      }
      tr:hover {
        background: #f7fafc;
      }
      .modulos {
        font-size: 0.85rem;
        background: #e6fffa;
        color: #234e52;
        padding: 0.3rem 0.6rem;
        border-radius: 6px;
        display: inline-block;
        margin: 0.1rem;
      }
      .no-modulos {
        color: #a0aec0;
        font-style: italic;
      }
      .footer {
        margin-top: 2rem;
        text-align: center;
        color: #718096;
      }
    </style>
  </head>
  <body>
    <header>
      <h1>📚 Listado de Alumnos DAM</h1>
      <p>Gestión de matrículas con Hibernate/JPA</p>
    </header>

    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Nombre Completo</th>
          <th>Email</th>
          <th>Módulos Matriculados</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="alumno" items="${alumnos}">
          <tr>
            <td>${alumno.id}</td>
            <td><strong>${alumno.nombre} ${alumno.apellidos}</strong></td>
            <td>${alumno.email}</td>
            <td>
              <c:choose>
                <c:when test="${empty alumno.modulos}">
                  <span class="no-modulos">No matriculado</span>
                </c:when>
                <c:otherwise>
                  <c:forEach
                    var="modulo"
                    items="${alumno.modulos}"
                    varStatus="status"
                  >
                    <span class="modulos"
                      >${modulo.nombre} (${modulo.curso})</span
                    >
                    <c:if test="${not status.last}">, </c:if>
                  </c:forEach>
                </c:otherwise>
              </c:choose>
            </td>
          </tr>
        </c:forEach>
      </tbody>
    </table>

    <div class="footer">
      <p>
        Backend: Hibernate 5.6.15 + JPA 2.2 | Frontend: JSP + JSTL | Base de
        Datos: MySQL 8
      </p>
      <p>Ciclo Formativo: <strong>DAM - Acceso a Datos</strong></p>
    </div>
    
  </body>
</html>
