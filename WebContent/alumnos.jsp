<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*,entidades.Alumno,entidades.OpcionCatalogo,java.net.URLEncoder" %>
<!doctype html><html lang="es"><head><link rel="stylesheet" href="${pageContext.request.contextPath}/css/StyleSheet.css"><meta charset="UTF-8"><title>Administración de alumnos</title>
</head>
<body>
	<header>  
	<b>Administración general</b>
	<a href="${pageContext.request.contextPath}/admin/alumnos">Alumnos</a>
	<a href="${pageContext.request.contextPath}/admin/docentes">Profesores</a>
	<a href="${pageContext.request.contextPath}/admin/cursos">Cursos</a>
	<span>Hola, ${sessionScope.nombre}</span>
	<a href="${pageContext.request.contextPath}/logout">Cerrar sesión</a>
	</header>
	<main><h1>Gestión de alumnos</h1> 
	<% String msg=(String)session.getAttribute("mensaje");
	if(msg!=null){%>
			<p class="ok"><%=msg%></p>
	<%session.removeAttribute("mensaje");}%>
	<% if(request.getAttribute("error")!=null){ %>
			<p class="error"><%=request.getAttribute("error")%></p>
	<% } %>
	<% Alumno ed=(Alumno)request.getAttribute("alumnoEditar");
	boolean editando=ed!=null;
	List<OpcionCatalogo> paises=(List<OpcionCatalogo>)request.getAttribute("paises"), provincias=(List<OpcionCatalogo>)request.getAttribute("provincias"), localidades=(List<OpcionCatalogo>)request.getAttribute("localidades");
	%>
	 <h2><%=editando?"Modificar alumno":"Alta de alumno"%></h2>	
	<form method="post" action="${pageContext.request.contextPath}/admin/alumnos">
			<input type="hidden" name="accion" value="<%=editando?"modificar":"crear"%>">
			<%if(editando){%>
					<input type="hidden" name="id" value="<%=ed.getId()%>">
			<%}%>
			<div class="form-grid">
					<label>Legajo *<input type="number" name="legajo" min="1" required value="<%=editando?ed.getLegajo():""%>"></label>
					<label>DNI *<input type="number" name="dni" min="1" required value="<%=editando?ed.getDni():""%>"></label>
					<label>Nombre *<input name="nombre" maxlength="45" required value="<%=editando?ed.getNombre():""%>"></label>			
					<label>Apellido *<input name="apellido" maxlength="45" required value="<%=editando?ed.getApellido():""%>"></label>
					<label>Fecha de nacimiento<input type="date" name="fechaNac" value="<%=editando&&ed.getFechaNac()!=null?ed.getFechaNac():""%>"></label>
					<label>Dirección<input name="direccion" maxlength="45" value="<%=editando&&ed.getDireccion()!=null?ed.getDireccion():""%>"></label>
					<label>Email *<input type="email" name="email" maxlength="45" required value="<%=editando?ed.getEmail():""%>"></label>
					<label>Teléfono<input type="number" name="telefono" min="0" value="<%=editando&&ed.getTelefono()!=null?ed.getTelefono():""%>"></label>
					<label>País *<select name="pais" id="pais" required>
							<option value="">Seleccione país</option>
							<%for(OpcionCatalogo o:paises){%>
									<option value="<%=o.getId()%>" <%=editando&&ed.getPaisId()==o.getId()?"selected":(!editando&&o.getId()==1?"selected":"")%>>
											<%=o.getDescripcion().replace('_',' ')%>
									</option>
							<%}%></select>
					</label>
					<label>Provincia *<select name="provincia" id="provincia" required><option value="">Seleccione provincia</option>
					<%for(OpcionCatalogo o:provincias){%>
							<option data-pais="<%=o.getPadreId()%>" value="<%=o.getId()%>" <%=editando&&ed.getProvinciaId()==o.getId()?"selected":(!editando&&o.getId()==1?"selected":"")%>>
							<%=o.getDescripcion().replace('_',' ')%>
							</option>
					<%}%>
					</select></label>
					<label>Localidad *<select name="localidad" id="localidad" required><option value="">Seleccione localidad</option>
					<%for(OpcionCatalogo o:localidades){%>
							<option data-provincia="<%=o.getPadreId()%>" value="<%=o.getId()%>" <%=editando&&ed.getLocalidadId()==o.getId()?"selected":(!editando&&o.getId()==1?"selected":"")%>>
							<%=o.getDescripcion().replace('_',' ')%>
							</option>
					<%}%>
					</select></label>
					<input type="hidden" name="carrera" value="<%=editando?ed.getCarreraId():1%>">
			</div>
			<button type="submit"><%=editando?"Guardar cambios":"Dar de alta alumno"%></button>
			<%if(editando){%><a href="${pageContext.request.contextPath}/admin/alumnos">Cancelar edición</a><%}%>
	</form>
	
<h2>Alumnos activos</h2>
<form method="get" action="${pageContext.request.contextPath}/admin/alumnos">
<input name="buscar" placeholder="Buscar nombre, apellido, legajo, DNI o email" value="<%=request.getAttribute("buscar")%>">
<button type="submit">Buscar</button></form>
	<p>Los campos de cada fila se pueden editar directamente. Presione «Guardar» para aplicar los cambios.</p>
	<div class="table-wrap">
	<table>
	<thead>
	<tr><th>Legajo</th><th>DNI</th><th>Nombre</th><th>Apellido</th><th>Fecha de nacimiento</th><th>Dirección</th><th>Email</th><th>Teléfono</th><th>País</th><th>Provincia</th><th>Localidad</th><th>Acciones</th></tr>
	</thead>
	<tbody>
		<% List<Alumno> lista=(List<Alumno>)request.getAttribute("alumnos");
		if(lista!=null&&!lista.isEmpty()){for(Alumno a:lista){%>
			<tr class="editing">
			<td><form id="editar-<%=a.getId()%>" method="post" action="${pageContext.request.contextPath}/admin/alumnos">
						<input type="hidden" name="accion" value="modificar">
						<input type="hidden" name="id" value="<%=a.getId()%>">
						<input type="hidden" name="carrera" value="<%=a.getCarreraId()%>">
						<input type="number" name="legajo" min="1" required value="<%=a.getLegajo()%>">
					</form>
			</td>
			<td><input type="number" name="dni" min="1" required value="<%=a.getDni()%>" form="editar-<%=a.getId()%>"></td>
			<td><input name="nombre" maxlength="45" required value="<%=a.getNombre()%>" form="editar-<%=a.getId()%>"></td>
			<td><input name="apellido" maxlength="45" required value="<%=a.getApellido()%>" form="editar-<%=a.getId()%>"></td>
			<td><input type="date" name="fechaNac" value="<%=a.getFechaNac()==null?"":a.getFechaNac()%>" form="editar-<%=a.getId()%>"></td>
			<td><input name="direccion" maxlength="45" value="<%=a.getDireccion()==null?"":a.getDireccion()%>" form="editar-<%=a.getId()%>"></td>
			<td><input type="email" name="email" maxlength="45" required value="<%=a.getEmail()%>" form="editar-<%=a.getId()%>"></td>
			<td><input type="number" name="telefono" min="0" value="<%=a.getTelefono()==null?"":a.getTelefono()%>" form="editar-<%=a.getId()%>"></td>
			<td>
				<select name="pais" class="pais" required form="editar-<%=a.getId()%>">
					<%for(OpcionCatalogo o:paises){%>
						<option value="<%=o.getId()%>" <%=a.getPaisId()==o.getId()?"selected":""%>>
							<%=o.getDescripcion().replace('_',' ')%>
						</option>
					<%}%>
				</select>
			</td>
			<td><select name="provincia" class="provincia" required form="editar-<%=a.getId()%>"><%for(OpcionCatalogo o:provincias){%><option data-pais="<%=o.getPadreId()%>" value="<%=o.getId()%>" <%=a.getProvinciaId()==o.getId()?"selected":""%>><%=o.getDescripcion().replace('_',' ')%></option><%}%></select></td>
			<td><select name="localidad" class="localidad" required form="editar-<%=a.getId()%>"><%for(OpcionCatalogo o:localidades){%><option data-provincia="<%=o.getPadreId()%>" value="<%=o.getId()%>" <%=a.getLocalidadId()==o.getId()?"selected":""%>><%=o.getDescripcion().replace('_',' ')%></option><%}%></select></td>
			<td class="actions"><button type="submit" form="editar-<%=a.getId()%>">Guardar</button>
			
			<form method="post" action="${pageContext.request.contextPath}/admin/alumnos" onsubmit="return confirm('¿Dar de baja lógicamente a este alumno?');">
				<input type="hidden" name="accion" value="baja">
				<input type="hidden" name="id" value="<%=a.getId()%>">
					<button class="danger" type="submit">Baja lógica</button>
			</form>
			</td>
			</tr>
		<%}}else{%><tr><td colspan="12">No hay alumnos que coincidan con la búsqueda.</td></tr><%}%>
	</tbody>
	</table>
	</div>	
	<nav>
	<% int pag=(Integer)request.getAttribute("pagina"),pags=(Integer)request.getAttribute("paginas");
	String bus=(String)request.getAttribute("buscar");
	for(int i=1;i<=pags;i++){%>
			<a href="${pageContext.request.contextPath}/admin/alumnos?pagina=<%=i%>&amp;buscar=<%=URLEncoder.encode(bus,"UTF-8")%>">
					<%=i%>
			</a> 
	<%}%>
	</nav>
	</main>
	
	<script>
	function filtrar(select, atributo, valor) {
	 var anterior=select.value, opciones=select.options, elegido=false;
	 for(var i=0;i<opciones.length;i++){var op=opciones[i];if(!op.value)continue;var mostrar=op.getAttribute(atributo)===String(valor);op.hidden=!mostrar;if(mostrar&&op.value===anterior)elegido=true;}
	 if(!elegido){for(var j=0;j<opciones.length;j++){if(!opciones[j].hidden&&opciones[j].value){select.value=opciones[j].value;break;}}}
	}
	function configurar(fila){
	 var pais=fila.querySelector('.pais'),prov=fila.querySelector('.provincia'),loc=fila.querySelector('.localidad');
	 if(!pais||!prov||!loc)return;
	 function fp(){filtrar(prov,'data-pais',pais.value);fl();}
	 function fl(){filtrar(loc,'data-provincia',prov.value);}
	 pais.addEventListener('change',fp);prov.addEventListener('change',fl);fp();
	}
	document.querySelectorAll('tr.editing').forEach(configurar);
	var p=document.getElementById('pais'),pr=document.getElementById('provincia'),lo=document.getElementById('localidad');
	if(p&&pr&&lo){p.addEventListener('change',function(){filtrar(pr,'data-pais',p.value);filtrar(lo,'data-provincia',pr.value);});pr.addEventListener('change',function(){filtrar(lo,'data-provincia',pr.value);});p.dispatchEvent(new Event('change'));}
	</script>
</body>
</html>
