<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*,entidades.Curso" %>
<!doctype html>
<html lang="es">
<head>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/StyleSheet.css">
	<meta charset="UTF-8">
	<title>Mis cursos</title>
</head>

<body>
	<header>
		<b>Panel docente</b>
		<span>${sessionScope.nombre}</span>
		<a href="${pageContext.request.contextPath}/logout">Cerrar sesión</a>
	</header>	
	<main>
	<h1>Mis cursos</h1>
	<p>Seleccioná un curso para ver sus alumnos, cargar notas individuales o aplicar calificaciones masivas.</p>
	<table>
	<thead><tr><th>Curso</th><th>Materia</th><th>Año</th><th>Semestre</th><th>Capacidad</th><th>Acción</th></tr></thead>
	<tbody>
		<% List<Curso> cursos=(List<Curso>)request.getAttribute("cursos"); if(cursos!=null && !cursos.isEmpty()){ for(Curso c:cursos){ %>
		<tr><td><%=c.getDescripcion()%></td>
		<td><%=c.getMateria()%></td>
		<td><%=c.getAnio()%></td>
		<td><%=c.getSemestre()%></td>
		<td><%=c.getCapacidad()%></td>
		<td><a href="${pageContext.request.contextPath}/docente/notas?curso=<%=c.getId()%>">Ver alumnos y gestionar notas</a></td></tr>
		<% }
		} else { %>
			<tr><td colspan="6">No tenés cursos asignados actualmente.</td></tr>
		<% } %>
	</tbody>
	</table>
	</main>
</body>
</html>
