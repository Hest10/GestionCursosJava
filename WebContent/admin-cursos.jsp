<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.*,entidades.Curso" %>
<!doctype html>
<html lang="es">
<head>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/StyleSheet.css">
	<meta charset="UTF-8">
	<title>Administrar cursos</title>
</head>
<body>
	<header>
		<b>Administración general</b>
		<a href="${pageContext.request.contextPath}/admin/alumnos">Alumnos</a>
		<a href="${pageContext.request.contextPath}/admin/docentes">Profesores</a>
		<a href="${pageContext.request.contextPath}/logout">Cerrar sesión</a>
	</header>	
	<main>
		<h1>Alta de curso</h1>
		<p>Las materias existentes se seleccionan de la base; no se editan desde el sistema.</p>
		<%if(request.getAttribute("error")!=null){%>
			<p class="error">${error}</p>
		<%}%>
		<%String msg=(String)session.getAttribute("mensaje"); if(msg!=null){%>
			<p class="ok"><%=msg%></p>
			<%session.removeAttribute("mensaje");
		}%>
	<form method="post">
		<label>Descripción</label>
		<input name="descripcion" required maxlength="45">
		<label>Materia</label>
		<select name="materia" required><%for(Map<String,String>m:(List<Map<String,String>>)request.getAttribute("materias")){%>
			<option value="<%=m.get("id")%>"><%=m.get("nombre")%></option><%}%>
		</select>
		<label>Docente</label>
		<select name="docente" required><%for(Map<String,String>d:(List<Map<String,String>>)request.getAttribute("docentes")){%>
			<option value="<%=d.get("id")%>"><%=d.get("nombre")%></option><%}%>
		</select>
		<label>Año</label>
		<input type="number" name="anio" min="2000" max="2100" required>
		<label>Semestre</label>
		<select name="semestre">
			<option value="1">1</option>
			<option value="2">2</option>
		</select>
		<label>Cantidad máxima de alumnos</label>
		<input type="number" name="capacidad" min="1" required>
		<button>Crear curso</button>
	</form>	
	<h2>Cursos activos</h2>
	<table>
	<tr><th>Curso</th><th>Materia</th><th>Docente</th><th>Año</th><th>Semestre</th><th>Capacidad</th><th>Alumnos</th></tr>
	<%for(Curso c:(List<Curso>)request.getAttribute("cursos")){%>
	<tr>
	<td><a href="${pageContext.request.contextPath}/admin/curso-alumnos?curso=<%=c.getId()%>"><%=c.getDescripcion()%></a></td><td><%=c.getMateria()%></td><td><%=c.getDocenteNombre()%></td><td><%=c.getAnio()%></td><td><%=c.getSemestre()%></td><td><%=c.getCapacidad()%></td><td><a href="${pageContext.request.contextPath}/admin/curso-alumnos?curso=<%=c.getId()%>">Asignar alumnos</a></td></tr><%}%>
	</table>
	</main>
</body>
</html>
