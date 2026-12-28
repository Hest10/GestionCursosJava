<%@ page pageEncoding="UTF-8" contentType="text/html; charset=UTF-8" %>
<!doctype html>
<html lang="es">
<head>
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/StyleSheet.css">
	<meta charset="UTF-8">
		<title>Ingreso</title>
</head>
<body>
	<main class="panel">
		<h1>Gestión de cursos</h1>
		<p>Ingresá con tu usuario y contraseña.</p>
			<% if(request.getAttribute("error")!=null){ %>
				<p class="error"><%=request.getAttribute("error")%></p>
			<% } %>
			<% String rt=(String)request.getAttribute("returnTo"); 
			if(rt==null) rt=request.getParameter("returnTo"); 
			if(rt==null) rt=""; 
			rt=rt.replace("&","&amp;").replace("\"","&quot;").replace("<","&lt;").replace(">","&gt;"); %>		
		<form method="post" action="${pageContext.request.contextPath}/login">
			<input type="hidden" name="returnTo" value="<%=rt%>">
			<label>Usuario</label>
			<input name="usuario" required>
			<label>Contraseña</label>
			<input type="password" name="clave" required>
			<button>Ingresar</button>
		</form>
	</main>
</body>
</html>
