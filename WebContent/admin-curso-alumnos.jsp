<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<% Map<String,Object> curso=(Map<String,Object>)request.getAttribute("curso"); List<Map<String,Object>> alumnos=(List<Map<String,Object>>)request.getAttribute("alumnos"); %>
<!doctype html>
<html lang="es">
<head>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/StyleSheet.css">
	<meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
	<title>Alumnos del curso</title>
</head>

<body>
<header>
	<b>Administración general</b>
	<a href="${pageContext.request.contextPath}/admin/cursos">Volver a cursos</a>
	<a href="${pageContext.request.contextPath}/admin/alumnos">Alumnos</a>
	<a href="${pageContext.request.contextPath}/admin/docentes">Profesores</a>
	<a href="${pageContext.request.contextPath}/logout">Cerrar sesión</a>
</header>

<main>
	<h1>Asignar alumnos al curso</h1>
	<p><strong>Curso:</strong> 
		<%=curso.get("descripcion")%> &nbsp;|&nbsp; 
		<strong>Materia:</strong> 
		<%=curso.get("materia")%> &nbsp;|&nbsp; 
		<strong>Docente:</strong> 
		<%=curso.get("docente")%>
	</p>
	<p>
		<strong>Capacidad máxima:</strong> 
		<%=curso.get("capacidad")%> 
		alumnos. Marcá los alumnos que deben estar inscriptos; al guardar, los no marcados quedarán desinscriptos de este curso.
	</p>
	
	<% String ok=(String)session.getAttribute("mensaje"); 
	if(ok!=null){ %>
		<p class="ok"><%=ok%></p>
		<%session.removeAttribute("mensaje");
	}%>
	<% String err=(String)session.getAttribute("errorCursoAlumnos"); 
	if(err!=null){ %>
		<p class="error">
			<%=err%>
		</p>
		<%session.removeAttribute("errorCursoAlumnos");}%>
				
	<!-- Formulario de inscripción -->	
	<form method="post" action="${pageContext.request.contextPath}/admin/curso-alumnos" id="formInscripcion">
		<input type="hidden" name="curso" value="<%=curso.get("id")%>">
		<div class="acciones">
			<label for="filtro">Buscar alumno</label>
			<input id="filtro" type="search" placeholder="Nombre, apellido, legajo o DNI">
			<span id="contador"></span>
		</div>
			<table class="tabla-alumnos"><thead><tr><th>Inscribir</th><th>Legajo</th><th>DNI</th><th>Apellido</th><th>Nombre</th></tr></thead>
			<tbody>
			<% for(Map<String,Object> a:alumnos){
					String id=String.valueOf(a.get("id"));
					boolean inscrito=Boolean.TRUE.equals(a.get("inscrito")); %>
					<tr class="fila-alumno">
						<td>
							<input type="checkbox" class="check-alumno" name="alumno"  value="<%=id%>" <%=inscrito?"checked":""%> aria-label="Inscribir alumno <%=a.get("apellido")%>, <%=a.get("nombre")%>">
						</td>
						<td><%=a.get("legajo")==null?"":a.get("legajo")%></td>
						<td><%=a.get("dni")==null?"":a.get("dni")%></td>
						<td><%=a.get("apellido")%></td>
						<td><%=a.get("nombre")%></td>
					</tr>
			<% } %>
			</tbody>
			</table>
		<div class="acciones" style="margin-top:1rem">
			<button type="submit">Guardar inscripción</button>
			<a href="${pageContext.request.contextPath}/admin/cursos">Cancelar y volver</a>
		</div>
	</form>
</main>
<script>
	(function(){
	var capacidad=<%=curso.get("capacidad")%>,
		checks=[].slice.call(
				document.querySelectorAll('.check-alumno')
		),
		contador=document.getElementById('contador'),
		form=document.getElementById('formInscripcion'),
		filtro=document.getElementById('filtro');	
	function actualizar(){
		var n=checks.filter(function(c){
			return c.checked;
		}).length;
		contador.textContent='Seleccionados: '+n+' / '+capacidad;
		contador.style.fontWeight=n>capacidad?'bold':'normal';
		checks.forEach(function(c){
			c.closest('tr').classList.toggle('fila-seleccionada',c.checked);
		});
	}checks.forEach(function(c){
		c.addEventListener('change',actualizar);
		});
		filtro.addEventListener('input',function(){
			var t=filtro.value.toLocaleLowerCase();
			document.querySelectorAll('.fila-alumno').forEach(function(tr){
				tr.style.display=tr.textContent.toLocaleLowerCase().indexOf(t)>=0?'':'none';});
			});
			form.addEventListener('submit',function(e){
				if(checks.filter(function(c){
					return c.checked;
				}).length>capacidad){
					e.preventDefault();
					alert('La selección supera la capacidad máxima del curso.');
				}});
			actualizar();})();
</script>

</body>
</html>
